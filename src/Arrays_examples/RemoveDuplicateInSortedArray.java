package Arrays_examples;

public class RemoveDuplicateInSortedArray {
	
	public static void main(String args[]) {
		
		int num[] = {1,1,2};
		int result = num.length;
		result =removeDuplicate(num);
//		for (int i = 0; i < result; i++)
  //          System.out.print(num[i] + " ");
		System.out.println(result);
	}

	private static int removeDuplicate(int[] num) {
		 
		int j =1;
		for(int i =1; i<num.length; i++) {
			if(num[i] != num[i-1]) {
				num[j] = num[i];
				j++;
			}
		}
		
		return j++;
	}

}
