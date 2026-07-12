package StringAllProgramPractice;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
public static void main(String args[]) {
	
	String str ="ProgrammingsPerPerson";
	
	Map<Character,Integer> charCount = new HashMap<>();
	
	char[] characters = str.toCharArray();
	
//	Traverser the string
	for(char ch :characters) {
		if(charCount.containsKey(ch)) {
			charCount.put(ch,charCount.get(ch)+1);
		}else {
			charCount.put(ch,1);		}
	}
	System.out.println("Character Count is:\n"+charCount);

}

}