package java8Excersize;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class AllLambdaPractice {

	public static void main(String[] args) {
	
		//Iterator using Lambda
		Map<String,Integer> map = new HashMap();
		map.put("Java", 8);
		map.put("Python", 5);
		map.put("C", 80);
		map.forEach((key,value)->System.out.println(key + " "+value));
	
		//Checking Optional with lambda
		
		System.out.println();
		System.out.println("**********Checking Optional with lambda*****");
		Optional<String> optional = Optional.ofNullable("Java");
		optional.ifPresent(s->System.out.println("Value is present "+s));
	
	
		System.out.println();
		System.out.println("**********Comparator  with lambda*****");
	List<String>  list = Arrays.asList("Java","Kafka","Python","AA","Cobol","BootStrap");
	list.sort(Comparator.comparingInt(String::length));
	list.forEach(System.out::println);
	System.out.println();
	System.out.println();
	
	System.out.println("********Sort using sorted ********");
	list.stream().sorted();
	System.out.println("Sort using sorted"+list);
	
	System.out.println();
	
	System.out.println("********Sort Desc using sorted ********");
	list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
	//System.out.println("Sorting using desc"+descList);
	
	System.out.println();
	System.out.println();
	String str="adsfafzzfd";
	char[] c= str.toCharArray();
	Arrays.sort(str.toCharArray());
	
	System.out.println("sort string " + str);

	System.out.println("*******SUM of Integer from List **********");

	List<Integer> numbers=Arrays.asList(20,50,80,91);
	int sum = numbers.stream().mapToInt(Integer::intValue).sum();
	System.out.println("Sum of Numbers"+sum);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
	
	
}
