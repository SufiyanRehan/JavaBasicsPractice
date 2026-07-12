package Arrays_examples;

import java.util.Arrays;
import java.util.Comparator;

public class Sortarray {

	public static void main(String[] args) {
	       int[] arr = {5, 2, 9, 1, 7, 4};

           // Ascending
	       Arrays.sort(arr);
	       System.out.println("Ascending: " + Arrays.toString(arr));
	      

           // Descending
	       Integer[] boxed = Arrays.stream(arr).boxed().toArray(Integer[]::new);
	       Arrays.sort(boxed, Comparator.reverseOrder());
           System.out.println("Descending: " + Arrays.toString(arr));

           	int a= Arrays.stream(arr).sum();
           	System.out.println(a);
	}
}
