package Arrays_examples;

import java.util.Arrays;

public class RemoveDuplicate {

	public static void main(String[] args) {
		
		int[] a= {3,4,4,3,5,6,7};
		
		System.out.println("Before removing"+Arrays.toString(a));
		int[] b= Arrays.stream(a).distinct().toArray();
		
		
		System.out.println("After removing"+Arrays.toString(b));
	}
}
