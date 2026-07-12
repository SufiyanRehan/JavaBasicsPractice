package StringAllProgramPractice;

import java.util.Arrays;


//count the frequency of perticular word e.g word 'the'
public class OneParticularWordCount {

	public static void main(String[] args) {
		
		String sentence = "the quick brown fox jumps over the lazy dog";
		
		String word = "the";
		
		long count = Arrays.stream(sentence.split(" ")).filter(w->w.equals(word)).count();
		System.out.println(count);
		
		long c= Arrays.stream(sentence.split("\\s")).filter(w->w.equals(word)).count();
        System.out.println("Frequency of word '" + word + "' is: " + count);
		
	}
}
