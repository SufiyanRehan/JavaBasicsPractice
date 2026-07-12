package Arrays_examples;

public class BinarySearchAlgo {

	public static void main(String[] args) {
		
		BinarySearchAlgo ob = new BinarySearchAlgo();
		
		int arr[]= {2,3,4,10,40};
		int n = arr.length;
		int targetValue= 10;
		int result =ob.binarySeach(arr,targetValue);
		if (result== -1) {
			System.out.println("Element Not Found in Array");
		}else {
			System.out.println("Element found at index:"+result);
		}
	}

	private int binarySeach(int[] arr, int targetValue) {
			
		int low =0;
		int high = arr.length - 1;
		
		while(low <= high) {
			
			int mid = (low + high) /2;
			
			if(arr[mid] == targetValue) {
				return mid;
			}
			if( arr[mid] < targetValue) {
				low = mid + 1; 
			}
			else {
				high = mid - 1;
			}
		}
		return -1;
		
		
	}

}
