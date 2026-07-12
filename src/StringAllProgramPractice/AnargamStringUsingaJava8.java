package StringAllProgramPractice;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AnargamStringUsingaJava8 {
public static void main(String[] args) {
	
	
	//Uisng java 8
	String s11="caqt";
	String s22="acrt";




	Map<String,Long> string1= s11.chars()
				.mapToObj(c->String.valueOf((char)c))
				.collect(Collectors.groupingBy(Function.identity(),
						Collectors.counting()));

	System.out.println("String 1"+string1);

Map<String,Long> string2=s22.chars().
				mapToObj(c->String.valueOf((char)c)).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

boolean istrue = string1.equals(string2);
if(istrue) {
	System.out.println("Anargam Stirng");
	}
else {
	System.out.println("Not Anaragam");
	}

}
	
	
	}
