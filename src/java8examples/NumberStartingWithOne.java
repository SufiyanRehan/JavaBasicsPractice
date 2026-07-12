package java8examples;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NumberStartingWithOne {

	public static void main(String[] args) {
		 List<String> myList = Arrays.asList("ddeee","qqww","dred","aqq","qytre","qqppp");
		 
		 List<String> a =myList.stream().filter(i-> i.startsWith("d")).collect(Collectors.toList());
	
		 		System.out.println(myList.stream().filter(p ->p.startsWith("q")).collect(Collectors.toList()));
		 		myList.stream().filter(q->q.startsWith("q")).findAny().ifPresent(System.out::println);;
		 System.out.println(a);
		 
	}

}
