package Arrays_examples;

import java.util.Arrays;

public class FIndLargestElement {

	public static void main(String[] args) {

		int [] arr= {8,19,4,2,0,99};
		System.out.println("Largest Elment is Using BruteForce Approch :"+isSorted(arr));
		
		System.out.println("Largest Elment is Using Recursuve Approch:"+isSortedRecursiveMethod(arr));
		
		}

//Using Brute Force Method
	private static int isSorted(int[] arr) {
		Arrays.sort(arr);
		
		return arr[arr.length-1];
	}

	//Using Recursive Method
	private static int isSortedRecursiveMethod(int[] arr) {

		int max= arr[0];
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] > max ) {
				max= arr[i];
			}
		}
		return max;
	}
	
}
