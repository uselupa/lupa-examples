package demo;

import java.util.Optional;

/** Lambdas that are called and lambdas that are not, written on the line that hands them over and on lines of their own. */
public class LambdaDemo {

    static Optional<String> find(String key) {
        return key.startsWith("a") ? Optional.of(key) : Optional.empty();
    }

    static String resolve(String hit, String miss) {
        Optional<String> neverCalled = find(hit).or(() -> find("a-never"));
        Optional<String> called = find(miss).or(() -> find("a-called"));
        Optional<String> blockNeverCalled = find(hit)
                .or(() -> {
                    return find("a-block-never");
                });
        Optional<String> blockCalled = find(miss)
                .or(() -> {
                    return find("a-block-called");
                });
        return neverCalled.get() + called.get() + blockNeverCalled.get() + blockCalled.get();
    }

    public static void main(String[] args) throws Exception {
        for (int i = 0; ; i++) {
            System.out.println(resolve("abc", "zzz"));
            Thread.sleep(300);
        }
    }
}
