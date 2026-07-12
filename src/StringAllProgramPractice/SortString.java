package StringAllProgramPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SortString {

	public static void main(String[] args) {
		//first way
			String str="sucess";
			char[] chars= str.toCharArray();
			Arrays.sort(chars);
			String sortedString=new String(chars);
			System.out.println(sortedString);

			//second way
			   // Step 1: Convert to List<Character>
	        List<Character> charList = new ArrayList<>();
	        for (char ch : str.toCharArray()) {
	            charList.add(ch);
	        }

	        // Step 2: Sort in ascending order (default)
	        Collections.sort(charList);
	        
	        System.out.println("ascending order" + charList);
	        
	      
	        // Step 2: Sort in decscending order 
		      
	        Collections.sort(charList,(c1,c2)-> c1>c2?-1:c1<c2?1:0); 
	        
	        System.out.println("decscending order" + charList);

	        
	        //Using Java8 method assending order
	        
	        String sortedString1 = str.chars()
	        						.mapToObj(c->(char)c)
	        						.sorted()
	        						.map(String::valueOf)
	        						.collect(Collectors.joining());
	        
	        System.out.println("sortd srting"+sortedString1);
	}

}
