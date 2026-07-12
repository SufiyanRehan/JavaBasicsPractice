package java8examples;

import java.util.Arrays;
import java.util.List;

public class reduceExmaple {


	public static void main(String[] args) {

		
		List<Integer> myList = Arrays.asList(10,15,8,8,49,49,25,98,98,32,15);
		// myList.stream().reduce((e1,e2)->e1+e2).ifPresent(System.out::println);
		 
		 int i = myList.stream().reduce(0,(a1,a2)->a1+a2);
		// System.out.println("Sum is :"+i);
		 
		 
		 myList.stream().reduce((a,a1)->a+a1).ifPresent(System.out::println);
		 
	}

}
