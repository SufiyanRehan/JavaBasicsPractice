package Strings;

import java.util.Collections;

public class ReverseString {

	public static void main(String[] args) {
	
		String reverseSString = "NOPROBLEM";
		
		StringBuilder sb = new StringBuilder(reverseSString);
		sb.reverse();
		System.out.println(" ReveserString is "+sb);
		
	}
}
