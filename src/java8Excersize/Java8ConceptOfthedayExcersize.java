package java8Excersize;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Java8ConceptOfthedayExcersize {

	public static void main(String[] args) {

		List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
        
		//print only even numbers 
        listOfIntegers.stream().filter((i->i%2==0)).forEach(System.out::println);
        System.out.println("");
		
		//separet even and odd numbers using partiti
        
		Map<Boolean,List<Integer>> numbers = listOfIntegers.stream().collect(Collectors.partitioningBy(n->n%2==0));
		System.out.println("Even Munber"+numbers.get(true));
        System.out.println("Odd NUmbers"+numbers.get(false));
        System.out.println("");
        System.out.println("");
        
        //frequency of each character
        String str ="programming";
        Map<Character,Long> count = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println("Count Chars"+count);
        System.out.println("");
        System.out.println("");

        //frequnce count of list of string 
		 List<String> list = Arrays.asList("Apple","banana","Apple","banana");
		 Map<String,Long> countWord = list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		 System.out.println("CountWord"+ countWord);
		 System.out.println("");
	     System.out.println("");
        
	     //Sort the list  in ascending order
	     listOfIntegers.stream().sorted().forEach(System.out::println);
	     
	     //Sort the list in revers order 
	 	//List<Integer> l3 = list.stream().sorted((i1,i2)-> i2.compareTo(i1)).collect(Collectors.toList());

	     List<Integer> sortedList = listOfIntegers.stream().sorted((i,j)-> j.compareTo(i)).collect(Collectors.toList());
	     
	     List<Integer> sortedList1 =listOfIntegers.stream().sorted((i,j)->j.compareTo(i)).collect(Collectors.toList());
	     System.out.println("Sort in descnding order"+sortedList);
	     System.out.println("");
	     System.out.println("");
            
	     
	     
	
	}

}
