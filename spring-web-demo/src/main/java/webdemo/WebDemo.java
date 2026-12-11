package webdemo;

import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class WebDemo {

    public static void main(String[] args) {
        SpringApplication.run(WebDemo.class, args);
    }

    @GetMapping("/orders/{id}")
    public Map<String, Object> order(@PathVariable int id, @RequestParam(defaultValue = "EUR") String currency) {
        return Map.of("id", id, "currency", currency, "total", id * 12.5);
    }

    @GetMapping("/orders/{id}/pay")
    public Map<String, Object> pay(@PathVariable int id, @RequestParam String coupon) {
        if (!"SPRING10".equals(coupon)) {
            throw new IllegalArgumentException("unknown coupon");
        }
        return Map.of("id", id, "paid", true);
    }
}
