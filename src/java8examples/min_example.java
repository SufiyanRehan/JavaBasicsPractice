package java8examples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class min_example {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> l = new ArrayList<Integer>();
		l.add(20);
		l.add(55);
		l.add(33);
		l.add(3);
		l.add(9);
		l.add(5);
		l.add(80);
		//System.out.println(l);
		
		Integer i = l.stream().max((s1,s2)->s1.compareTo(s2)).get();
		
		List<Integer> numbers = Arrays.asList(3, 2, 2, 3, 7, 3, 5);

		Integer in = numbers.stream().max((i1,i2)->i1.compareTo(i2)).get();
		System.out.println(in);
		//System.out.println(i);
	}

}
