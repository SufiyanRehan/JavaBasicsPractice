package filter_practice;
import java.util.List;

public class PrintSpecificString {

    public static void main(String[] args) {

        List<String> courses = List.of("Spring", "Spring Boot", "API" , "Microservices","AWS", "PCF","Azure", "Docker", "Kubernetes");

            courses.stream().filter(c->c.contains("Spring")).forEach(System.out::println);

    }
}
