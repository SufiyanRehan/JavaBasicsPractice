package list_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {

	
	public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40);
        System.out.println("Before Remove"+numbers);
        
      List<Integer> no =  numbers.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println("After Remove Duplicate"+no);


        		
	}
}
