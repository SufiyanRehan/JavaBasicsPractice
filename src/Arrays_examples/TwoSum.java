package Arrays_examples;

import java.util.Arrays;

//Find a pair with the given sum in an array
//Input: nums = [8, 7, 2, 5, 3, 1]
//target = 10 Output: Pair found (8, 2) or Pair found (7, 3) 
//Input: nums = [5, 2, 6, 8, 1, 9]target = 12 Output: Pair not found

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        for(int i=0; i < n-1; i++){
         for(int j = i+1; j < n; j++){
             if(nums[i]+ nums[j]==target){
            
                 return new int[]{i,j};
             }
         }
        }    
        return new int[]{};	


         }

	public static void main(String args[]) {
		int[] nums = {8,7,2,5,3,1};
		int target = 9;
		int  [] result =  twoSum(nums,target);
		System.out.print(Arrays.toString(result));
		 // findPair(nums,target);
		usingTowPointers(nums,target);
		
	}

	private static void usingTowPointers(int[] nums, int target) {

		int left=0;
		int right= nums.length-1;
		while(left<right){
			int sum = nums[left]+nums[right];
			if(sum==target){
				System.out.println("Pair founding using Two Pointers");
				break;
			}else if(sum<target) {
				left++;

			}else{
				right--;
			}
		}
	}

	private static void findPair(int[] nums, int target) {
		/*
		 * 
		 * for(int i =0; i<nums.length-1;i++) {
		 * 
		 * for(int j=i+1;j<nums.length;j++) {
		 * 
		 * if(nums[i] + nums[j]== target) { System.out.printf ("Pair Found " +
		 * nums[i],nums[j]); } } } System.out.println("Pair Not found");
		 }*/
		
		int n = nums.length;
		for(int i = 0; i< n-1;i++) {
			for(int j = i+1; j<n; j++) {
				if(nums[i]+ nums[j] == target) {
					System.out.println("pair Found");
				}
			}
			}
		}
}


