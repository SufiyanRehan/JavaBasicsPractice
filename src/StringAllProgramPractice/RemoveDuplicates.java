package StringAllProgramPractice;

import java.util.stream.Collectors;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="afffbbccdd";
		System.out.println("Before Removing Duplicates =" + str);
		
	//	String resul =str.chars().distinct().collect(Collectors.joining());
		String rr=
				str.chars().mapToObj(c->String.valueOf((char)c)).distinct().sorted().collect(Collectors.joining());
				
        String result = str.chars()                           // IntStream of characters
                .mapToObj(c -> String.valueOf((char) c))    // Convert int to String
                .distinct()  
                .sorted()                               // Remove duplicates
                .collect(Collectors.joining());             // Join back to a string

        System.out.println("After Reomving Duplicates = "+result);
//    return result;

		

	}

}
