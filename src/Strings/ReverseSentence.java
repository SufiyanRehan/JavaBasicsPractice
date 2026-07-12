package Strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseSentence {
	
	public static void main(String[] args) {
		
		String sentence = "Java is Awesome";
		System.out.println("Before  " +  sentence);
		String reversed =
				Arrays.stream(sentence.split("\\s+"))
				.reduce((a,b)->b+ " " +a)
				.orElse(null);
		System.out.println("After  " + reversed.trim());


		//Using For  loop
		String[] words= sentence.split(" ");
		String revers= "";
		for(int i=words.length-1;i>=0;i--){
			revers+=words[i]+" ";
		}
		System.out.println("Reversed Word Using For Loop Method  = "+revers.trim());

		String[] words11= sentence.split("");
		String rwo= "";
		for(int i =words11.length-1;i>=0;i--){
			rwo +=words11[i]+"";
		}


		//Using Collections.reverse()
		List<String> words1= Arrays.asList(sentence.split(" "));
	//	System.out.println("Collection"+ Collections.reverse(words1));
		Collections.reverse(words1);
		String reversWord =String.join(" ",words1);
		System.out.println("Reverse sentence Using Collection.revers = " + reversWord);


			List<String> rr =Arrays.asList(sentence.split(""));
			Collections.reverse(rr);
			String rs=String.join(""+rr);
		System.out.println(""+rs);



	}
}

