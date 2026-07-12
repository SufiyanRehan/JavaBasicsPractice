package sorting;

import java.util.ArrayList;
import java.util.List;

public class FindMinimumAndMaxValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list = new ArrayList();
		list.add(10);
		list.add(20);
		list.add(3);
		list.add(80);
		list.add(15);
		list.add(60);
		System.out.println("Before Sorting " + list);
		
		Integer min  = list.stream().min((i1,i2)->i1.compareTo(i2)).get();
		
		//second way
		Integer min1 = list.stream().min(Integer::compareTo).orElseThrow();
		
		System.out.println("Minimum value is "+min);

		
		Integer max= list.stream().max((i1,i2) -> i1.compareTo(i2)).get();
		int max1 =list.stream().max(Integer::compareTo).orElseThrow();
		System.out.println("MAx"+max1);
		System.out.println("Maximum value is "+max);
	}

}
