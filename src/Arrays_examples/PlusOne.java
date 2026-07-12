package Arrays_examples;

import java.util.Arrays;

public class PlusOne {

	public static void main(String[] args) {

		PlusOne one =  new PlusOne();
		
		int [] digits= {4,3,2,1};

		int n = digits.length;
		
			 int [] result = one.pluseOne(digits,n);
			 System.out.println(" "+Arrays.toString(result));
		
	}

	private int[] pluseOne(int[] digits, int n) {
		
		for (int i = n-1; i > 0; i--) {
			if(digits[i] < 9) {
				digits[i]++;
				return digits;
			}
			digits[i] =0;
		}
		
		digits = new int [digits.length + 1];
		digits[0]=1;
		return digits;
	}

}
