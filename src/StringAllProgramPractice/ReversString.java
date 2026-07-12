package StringAllProgramPractice;

import java.util.Collections;

public class ReversString {

	public static void main(String[] args) {
		String str="hello";
		StringBuilder sb= new StringBuilder(str).reverse();
		System.out.println(sb);


	//Using Character array
		
		
		char[] c = str.toCharArray();
		for(int i= c.length-1;i>=0;i--) {
			System.out.print(c[i]);
		}
	
	}
}
