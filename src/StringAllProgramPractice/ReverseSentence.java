package StringAllProgramPractice;

import java.util.Arrays;

public class ReverseSentence {
	
	public static void main(String[] args) {
		
		String sentence = "Java is Awesome";
		System.out.println("Before  " +  sentence);
		String reversed =  Arrays.stream(sentence.split("\\s+")).reduce((a,b)->b+ " " +a).orElse(null);
		String reve= Arrays.stream(sentence.split(" ")).reduce((a,b)->b+ " "+a).orElse(null);
		System.out.println("After reduce  " + reve);
		
		System.out.println("After  " + reversed);
		System.out.println();
		System.out.println();
		
		//Traditional approach 
		
		
		String[] words = sentence.split(" ");
		
		StringBuilder reversed1= new StringBuilder();

		
		for(int i =words.length-1; i>=0; i--) {
			reversed1.append(words[i]).append(" ");
		}
		System.out.println("resveerse sentence is === "+reversed1.toString());
		
		
		//
		String[] revWords = sentence.split("");
		StringBuilder sb2= new StringBuilder();
		for (int j = revWords.length-1;j>=0;j--){
			sb2.append(revWords[j]).append("");
		}
		System.out.println("This is second Sentence"+sb2.toString());
	}

}
