package java8examples;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class filterExample {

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
		List <Integer> l2 = l.stream().filter(i->i%2==0).collect(Collectors.toList());
		System.out.println(l2);
		
		
	}

}
