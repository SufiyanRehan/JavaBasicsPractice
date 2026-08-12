package Strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseString {

	public static void main(String[] args) {
	
		String reverseSString = "NOPROBLEM";
		
		StringBuilder sb = new StringBuilder(reverseSString);
		sb.reverse();
		System.out.println("ReveserString is " + sb);


		//Reverse Sentence  1. Reverse the entire string

		//output :margorp doog si sihT

		String sentence ="This is good program";

		String reversed = new StringBuilder(sentence).reverse().toString();
		System.out.println("Revers entire string ::  " + reversed);

		//2. Reverse the order of words (most common interview question)

		//output :: program good is This

		List<String> wordOrderReversed = Arrays.asList(sentence.split(" "));
		Collections.reverse(wordOrderReversed);
		System.out.println("Reversed Using Collections method ::  " + String.join(" ",wordOrderReversed));
		     //Or Using stream()
		System.out.println();
		String reverOrder = Arrays.stream(sentence.split(" ")).reduce((first,second)->second + " "+first).orElse("");
		System.out.println("Reversed Using Stream " +reverOrder);

		System.out.println();

		//3. Reverse each word individually
		//Output: sihT si doog margorp

		String result = Arrays.stream(sentence.split(" "))
				.map(word->new StringBuilder(word).reverse().toString())
				.collect(Collectors.joining(" "));
		System.out.println("Revers Each Word indiually ::" +result);



	}
}
