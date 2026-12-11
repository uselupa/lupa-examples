package webdemo;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class WebDemo {

    private static final Logger log = LoggerFactory.getLogger(WebDemo.class);

    public static void main(String[] args) {
        SpringApplication.run(WebDemo.class, args);
    }

    /** Fails only where the property demo.flaky is set, like a bug that a newer build has fixed. */
    @GetMapping("/orders/{id}/status")
    public Map<String, Object> status(@PathVariable int id, @org.springframework.beans.factory.annotation.Value("${demo.flaky:false}") boolean flaky) {
        if (flaky) {
            throw new IllegalStateException("status of order " + id + " is unknown");
        }
        return Map.of("id", id, "status", "PAID");
    }

    private final org.springframework.jdbc.core.JdbcTemplate jdbc;

    public WebDemo(org.springframework.jdbc.core.JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        jdbc.execute("create table if not exists items (id int primary key, order_id int, name varchar(40))");
        jdbc.update("merge into items (id, order_id, name) key (id) values (1, 7, 'bolt')");
        jdbc.update("merge into items (id, order_id, name) key (id) values (2, 7, 'nut')");
        jdbc.update("merge into items (id, order_id, name) key (id) values (3, 7, 'washer')");
    }

    /** Reads the items of an order one by one, the way an N+1 bug does. */
    @GetMapping("/orders/{id}/shipping")
    public Map<String, Object> shipping(@PathVariable int id, @org.springframework.beans.factory.annotation.Value("${server.port:8080}") int port) {
        log.info("asking the carrier about order {}", id);
        String answer = new org.springframework.web.client.RestTemplate().getForObject("http://127.0.0.1:" + port + "/orders/" + id + "?token=secret123", String.class);
        return Map.of("order", id, "carrier", answer == null ? "none" : "answered");
    }

    @GetMapping("/orders/{id}/items")
    public Map<String, Object> items(@PathVariable int id) {
        java.util.List<Integer> ids = jdbc.queryForList("select id from items where order_id = ?", Integer.class, id);
        java.util.List<String> names = new java.util.ArrayList<>();
        for (int item : ids) {
            names.add(jdbc.queryForObject("select name from items where id = ?", String.class, item));
        }
        jdbc.update("update items set name = name where order_id = ?", id);
        return Map.of("id", id, "items", names);
    }

    @GetMapping("/orders/{id}")
    public Map<String, Object> order(@PathVariable int id, @RequestParam(defaultValue = "EUR") String currency) {
        return Map.of("id", id, "currency", currency, "total", id * 12.5);
    }

    @org.springframework.web.bind.annotation.PostMapping("/orders/{id}/discount")
    public Map<String, Object> discount(@PathVariable int id, @org.springframework.web.bind.annotation.RequestBody Map<String, Object> body) {
        String code = String.valueOf(body.get("code"));
        log.info("discount for order {} with code {}", id, code);
        if (!"SPRING10".equals(code)) {
            throw new IllegalStateException("Coupon " + code + " is not active");
        }
        return Map.of("id", id, "discount", 10, "email", "buyer@example.com");
    }

    @GetMapping("/orders/{id}/pay")
    public Map<String, Object> pay(@PathVariable int id, @RequestParam String coupon) {
        log.info("paying order {} with coupon {}", id, coupon);
        if (!"SPRING10".equals(coupon)) {
            log.warn("coupon {} is not active", coupon);
            throw new IllegalArgumentException("unknown coupon");
        }
        return Map.of("id", id, "paid", true);
    }
}
