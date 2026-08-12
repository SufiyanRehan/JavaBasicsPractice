package StringAllProgramPractice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


public class AnargamString {

	public static void main(String args[]) {

		String s1 = "cat";
        String s2 = "acot";
        System.out.println("String are anargam Using Sorting:"+isAnargamUsingSorting(s1,s2));
        System.out.println("String are anargam Using Sorting:"+isAnargamUsingHashMap(s1,s2));
	}

	

	// Java Code to check if two Strings are anagrams of 
	// each other using sorting
	private static boolean isAnargamUsingSorting(String s1, String s2) {

	//	if(s1.length()!=s2.length()){return false;}
		char[] s1Array= s1.toCharArray();
		char[] s2Array = s2.toCharArray();
		
		Arrays.sort(s1Array);
		Arrays.sort(s2Array);
		
		return  Arrays.equals(s1Array,s2Array);
	}

	public  static boolean isAnargram(String s1, String s2) {
		char[] c1 = s1.toCharArray();
		char[] c2 = s2.toCharArray();
		Arrays.sort(c1);
		Arrays.sort(c2);
		return Arrays.equals(c1, c2);
	}

	public static boolean isAnar(String s11,String s22){
		char[] cb = s11.toCharArray();
		char[] cc= s22.toCharArray();

		Arrays.sort(cb);
		Arrays.sort(cc);
		return Arrays.equals(cb,cc);
	}

	
	
	
	
	
	
	
	
	// Java Code to check if two Strings are anagram of 
	// each other using Hash map
	
	private static boolean isAnargamUsingHashMap(String s1, String s2) {
		Map<Character,Integer> map = new HashMap<>();
		
		for(char ch :s1.toCharArray()) {
			map.put(ch, map.getOrDefault(ch,0)+1);
		}
		
		for(char ch:s2.toCharArray()) {
			map.put(ch,map.getOrDefault(ch, 0) - 1);
		}
		
		for(var pair : map.entrySet()) {
			if(pair.getValue()!=0) {
				return false;
			}
		}
			return true;
	}
	
	
}
