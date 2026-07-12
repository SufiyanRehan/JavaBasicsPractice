package java8examples;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CountCharInString {

	public static void main(String[] args) {
		String s= "Java AAAnnnBBV DDSS";
		countChar(s);
	}

	private static void countChar(String s) {
		
		Map<String,Long> map = Arrays.stream(s.split(""))
								.map(String::toLowerCase)
								.collect(Collectors.groupingBy(str->str,LinkedHashMap::new,Collectors.counting()));
		System.out.println(map);
	}

}
//{ =2, a=5, b=2, s=2, d=2, v=2, j=1, n=3}
//{j=1, a=5, v=2,  =2, n=3, b=2, d=2, s=2}
