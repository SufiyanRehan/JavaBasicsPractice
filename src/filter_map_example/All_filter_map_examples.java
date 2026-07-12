package filter_map_example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class All_filter_map_examples {
    public static void main(String[] args) {
            //30. Get distinct words of length > 4 in uppercase
        List<String> result = Arrays.asList("java", "spring", "boot", "spring", "hibernate");
        List<String> words =result.stream().distinct()
                .filter(w->w.length()>4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Words Are"+words); //Words Are[SPRING, HIBERNATE]



    }
}
