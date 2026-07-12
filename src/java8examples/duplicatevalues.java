package java8examples;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class duplicatevalues {

	public static void main(String[] args) {

		List<Integer> myList = Arrays.asList(10,15,8,8,49,49,25,98,98,32,15);
		
		List<Integer> l = myList.stream().distinct().collect(Collectors.toList());
		
		List<Integer> l1 =myList.stream().distinct().collect(Collectors.toList());
		Set <Integer> set = new HashSet<>();
		for(Integer num :l1){
			set.add(num);
		}
		System.out.println("sdgsg"+set);
		System.out.println(l);


	}

}
