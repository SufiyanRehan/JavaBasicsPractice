package javaCollections;

import java.util.Arrays;
import java.util.List;

public class ArrayasList {
	private static int printMissingElement(int[] elements, int totalElement) {
	
		int totalsum= totalElement * (totalElement+1)/2;
		
		int arraySum =0;
		for(int num: elements) {
			arraySum +=num;
		}
		return totalsum-arraySum;
		
		
	}
	
	
	
	public static void main(String args[]) {
		
		int elements[]= new int [] {2,4,7,5};
		//ArrayasList as= new ArrayasList();
		int findMissingnum = printMissingElement(elements,5);
		System.out.println("Missing number is:"+findMissingnum);
	}		
		
}

	

