package Arrays_examples;

import java.util.Arrays;

public class MoveZero {

	public static void main(String[] args) {

		
		 int[] nums= {0,1,0,3,12};
		    System.out.println("Before Move Zero:"+Arrays.toString(nums));
		     moveZero(nums);
		    System.out.println("After Move Zero"+Arrays.toString(nums));
	}

	public static void moveZero(int[] nums) {
			int insertposition =0;
			for(int i=0;i<nums.length;i++) {
				if(nums[i]!=0) {
					nums[insertposition]= nums[i];
					insertposition++;
				}
			}
			
			while (insertposition < nums.length) {
				nums[insertposition++]=0;
			}
	}

}
