package Arrays_examples;

import java.util.HashMap;
import java.util.Map;

public class BasicArray {

	public static void main(String[] args) {

		int[] arr = new int[5];
		int[] arr1 = {1,2,3,4,5};
		//System.out.println(arr.length);
		//System.out.println(arr.toString());
		
		for(int i=0; i<arr.length;i++) {
			//System.out.print(arr1 [ i ] );
		}
		
		int[] arr2 = {1, 2, 2, 3, 1, 4};
		Map<Integer, Integer> freq = new HashMap<>();
		for (int num : arr2) {
		    freq.put(num, freq.getOrDefault(num, 0) + 1);
		}
		System.out.println(freq); // {1=2, 2=2, 3=1, 4=1}

	}

}
