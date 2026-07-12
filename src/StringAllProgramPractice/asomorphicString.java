package StringAllProgramPractice;

import java.util.HashMap;
import java.util.Map;

public class asomorphicString {

	public static void main(String args[]) {
		String str1="add";
		String str2="egg";
		System.out.println("String is isomorphic::" +isAsomorphic(str1,str2));
		
	}

	private static boolean isAsomorphic(String str1, String str2) {
		
		if(str1.length() != str2.length()) {
			return false;
		}
		
		Map<Character,Character> charMap = new HashMap<>();
		
		for(int i=0; i<str1.length(); i++) {
			char orignal = str1.charAt(i);
			char replacement = str2.charAt(i);
			
			if(!charMap .containsKey(orignal)) {
				if(!charMap.containsValue(replacement))
					charMap.put(orignal,replacement);
				else
					return false;
			}
			else {
				 char mappedCharacter = charMap.get(orignal);
			        if (mappedCharacter != replacement)
			          return false;
			}
			}
		
		
		
		
		return true;
	}
}
