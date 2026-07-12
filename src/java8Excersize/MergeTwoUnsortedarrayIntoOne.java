package java8Excersize;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoUnsortedarrayIntoOne {
	public static void main(String[] args) {
		
		int[] a = new int[] {2,3,61,50,05,4};
		int[] b = new int[] {12,2,32,64,15,75,54};
		int[] c = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
		System.out.println(""+Arrays.toString(c));
	}

}
