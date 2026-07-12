package java8examples;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> l = new ArrayList<Integer>();
		l.add(20);
		l.add(55);
		l.add(33);
		l.add(3);
		l.add(9);
		l.add(5);
		l.add(80);
		System.out.println(l);
		
		List<Integer> l2= l.stream().sorted().collect(Collectors.toList());
		System.out.println("After Sorting L2"+l2);
		
		List<Integer> l3 = l.stream().sorted((s1,s2)->s1.compare(s1,s2)).collect(Collectors.toList());
		System.out.println("Using Comparator Soring"+l3);
		
		
		List<Integer> l4=l.stream().sorted((s1,s2) -> -s1.compareTo(s2)).collect(Collectors.toList());
		System.out.println("according to customized sorting order:"+l4);
	}

}
