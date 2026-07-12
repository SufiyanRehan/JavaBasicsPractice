package StringAllProgramPractice;

import java.util.Collections;

public class ReverseString {

	public static void main(String[] args) {
	

		String reverseSString = "NOPROBLEM";
		
		StringBuilder sb = new StringBuilder(reverseSString);
		sb.reverse();
		//System.out.println(" ReveserString is "+sb);

		StringBuilder sb2 = new StringBuilder(reverseSString);
		sb2.reverse();

		//second way using char array
		char[] ch= reverseSString.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			System.out.println(ch[i]);
		}

		char[] ch2 = reverseSString.toCharArray();
		for (int i = ch2.length-1;i>=0;i--){
			System.out.println(ch[i]);
		}

	}
}
