package java8examples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class countExample {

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
		
		//count which is grate the 10
		
		long countc =l.stream().filter(i->i>10).count();
		//System.out.println(countc);
		
		
		//Total no elements 
		 List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
		 
		 long c=myList.stream().count();
		 System.out.println(c);
		
		
	}

}
