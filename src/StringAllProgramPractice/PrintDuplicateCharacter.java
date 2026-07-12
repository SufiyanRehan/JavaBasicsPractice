package StringAllProgramPractice;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PrintDuplicateCharacter {

	
	public static void main(String[] args) {
        String str = "programming";

//        str.chars()
//            .mapToObj(c -> (char) c)
//            .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
//            .entrySet().stream()
//            .filter(e -> e.getValue() > 1)
//            .forEach(e -> System.out.print(e.getKey()));

        Map<Character,Long> charCount = str.chars()
        								.mapToObj(c->(char)c)
        								.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        		System.out.println(charCount);
        		
        		charCount.entrySet().stream().filter(c->c.getValue()>1).forEach(e->System.out.println(e.getKey()+"=>"+e.getValue()));
	
        		str.chars()
        		.mapToObj(c->(char)c)
        		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
        		.entrySet().stream()
        		.filter(en->en.getValue()>1)
        		.forEach(e->System.out.println(e.getKey()+" = "+e.getValue()));
	
	
	
	
	}

}
