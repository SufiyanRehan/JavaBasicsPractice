package StringAllProgramPractice;

import java.util.stream.Collectors;

public class AnargamStringUsingJava8 {

	
	public static void main(String[] args) {
	
		String str1 = "listen";
		String str2= "silentss";
		
		String sorted1= str1.chars().sorted().mapToObj(s->String.valueOf((char)s)).collect(Collectors.joining());
		System.out.println(sorted1);
		
		String sorted2 = str2.chars().sorted().mapToObj(s->String.valueOf((char)s)).collect(Collectors.joining());
		System.out.println(sorted2);
		
		System.out.println("Anargam String is: "+sorted1.equals(sorted2));
				
	
	}
	
}
