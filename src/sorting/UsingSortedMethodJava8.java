package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class UsingSortedMethodJava8 {

	public static void main(String[] args) {

		
		List<Integer> list = new ArrayList();
		list.add(10);
		list.add(20);
		list.add(3);
		list.add(80);
		list.add(15);
		list.add(60);
		System.out.println("Before Sorting " + list);
		
		List<String> strList = Arrays.asList("java","lambda","kafka","asbb");
		
		
		List<String> strListduplicate = strList.stream().sorted().collect(Collectors.toList());
		System.out.println("strDuplicate"+ strListduplicate);
		
		List<Integer> l1= list.stream().sorted().collect(Collectors.toList());
		//List<Integer> l12= list.stream().sort()
		
		
		System.out.println("natural or Ascending Sorting order " +l1);
		
		List<Integer> l2 = list.stream().sorted((i1,i2)-> -i1.compareTo(i2)).collect(Collectors.toList());
		
		//if we dnt want to minus symbol then use below
		List<Integer> l3 = list.stream().sorted((i1,i2)-> i2.compareTo(i1)).collect(Collectors.toList());

		
		System.out.println("Customize  Sorting order " +l2);

		System.out.println("Customize  Sorting order " +l3);
		
		
	}

}
