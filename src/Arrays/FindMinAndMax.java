package Arrays;

import java.util.Arrays;

public class FindMinAndMax {

	public static void main(String[] args) {
		 int[] arr= {5,9,100,1,999,15,0};
		 
		 int max=arr[0];
		 int min=arr[0];
		 for(int i=1;i<arr.length;i++) {
			 if(arr[i]>max)max=arr[i];
			 if(arr[i]<min)min=arr[i];
		 }
		 System.out.println("Max = " + max + " Min =" + min);
		 
		 System.out.println();
		 //Using java8 
		 int max1 =Arrays.stream(arr).max().orElseThrow();
		 
		 int minValue= Arrays.stream(arr).min().orElseThrow();

		 System.out.println("Maximum Value= "+max1 + " Minimum Value= " + minValue);
	}
}
