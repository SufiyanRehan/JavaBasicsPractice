package emp_operations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SortOperations {

	public static void main(String[] args) {
		
		
		//public void sortWithlambda() {
//			List<Employee> empList = Arrays.asList(
//					new Employee("abc",10,1000),
//					new Employee("pqr",20,2000),
//					new Employee("xyz",30,3000));
//			
//			empList.sort(null);
//		//}
		
			 List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
			 
			 List<Integer> sortedlist=listOfIntegers.stream().sorted().collect(Collectors.toList());
			 
			 System.out.println("Natural Sorting order"+sortedlist);
			 List<Integer>customizedSorting = listOfIntegers.stream().sorted((s1,s2)->s1.compareTo(s2)).collect(Collectors.toList());
			 System.out.println("customized"+customizedSorting);
			 
			 
			 List<String> list = Arrays.asList("Apple","banana","Apple","banana");
			 
			 //Frequencey of each element 
	Map<String, Long> count =		 list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
			 System.out.println("list"+count);
			 
			 //Reapeted charater
			 String input = "java programming";

		Map<Character,Long> repChar= input.chars()
				.mapToObj(c -> (char)c)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	
			System.out.println("Charecter Count "+repChar);
	
					
		Map<String,Long> listCount= list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println("NewwListCounting"+listCount);
		
		Map<Character,Long> charCount= input.chars()
				.mapToObj(ch->(char)ch)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
			
			
		}
}
