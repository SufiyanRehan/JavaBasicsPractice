package Strings;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MaxRepetingCharacterFromstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str= "javarepetingcharaterfromsting";
		//count each character in string and print it
		Map<Character,Long> result=str.chars()
								.mapToObj(c->(char)c)
								.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

		Map<Character,Long> res=
				str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

		Map<Character,Long> revChar= str.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));


		System.out.println("Count of Each Character"+result);
		
		Map.Entry<Character, Long> maxEntry = result.entrySet()
								.stream()
								.max(Map.Entry.comparingByValue())
								.orElse(null);
		if(maxEntry != null	) {
            System.out.println("Max repeating character: " + maxEntry.getKey() + " (Count: " + maxEntry.getValue() + ")");

		
		//ANother way 
            
 Map.Entry<Character,Long> countRept= str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		 	
		 	.entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
			System.out.println("Repeting " + countRept);
 


		
		}
	}
	

}
