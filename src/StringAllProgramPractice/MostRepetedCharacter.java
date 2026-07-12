package StringAllProgramPractice;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostRepetedCharacter {

	
	public static void main(String[] args) {
		String str= "programming";
        Map.Entry<Character, Long> mostRepeated = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);
            
            if (mostRepeated != null) {
                System.out.println("Most repeated: " + mostRepeated.getKey() + 
                                   " (" + mostRepeated.getValue() + " times)");
            }

	}
}
