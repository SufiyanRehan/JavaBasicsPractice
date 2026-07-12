package java8examples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Mapjava8 {

	public static void main(String[] args) {

		ArrayList<Integer> l = new ArrayList<Integer>();
		l.add(20);
		l.add(55);
		l.add(33);
		l.add(3);
		l.add(9);
		l.add(5);
		l.add(80);
		System.out.println(l);
		
		List<Integer> l2 = l.stream().map(m->m+5).collect(Collectors.toList());
		System.out.println(l2);
		
		List<Integer> l3 = l.stream().map(m->m*m).collect(Collectors.toList());
		System.out.println(l3);
	
	}

}
