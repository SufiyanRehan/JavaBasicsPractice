package Arrays;

import java.util.Arrays;

public class FindSum {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};
		int newarr= Arrays.stream(arr).reduce(0,Integer::sum);
		System.out.println(newarr);
	}
}
