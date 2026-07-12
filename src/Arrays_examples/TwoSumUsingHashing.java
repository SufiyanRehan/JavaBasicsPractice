package Arrays_examples;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumUsingHashing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums= {4,5,7,9,10,1,2};
		int target =3;
		int [] result= twoSum(nums,target);
		System.out.println(Arrays.toString(result));
	}
		public static int[] twoSum(int nums[],int target) {
			Map<Integer,Integer> map = new HashMap<>();
			
			int n = nums.length;
			
			for(int i= 0; i < n ; i++) {
				
				int compliment = target-nums[i];
				if(map.containsKey(compliment)) {
					return new int[] {map.get(compliment),i};
				}
				
				map.put(nums[i],i);
			}
			return  new int[] {};
		}
}

