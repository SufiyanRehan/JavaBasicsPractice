package filter_practice;

import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        Optional<String> value = Optional.ofNullable("null");

        value.ifPresent(v -> System.out.println(v));
        System.out.println(10+20+"Hello");
        System.out.println("Hello"+10+20);
    }
}
