package StringAllProgramPractice;

import java.util.HashMap;
import java.util.Map;

public class AsomorphicStringUsingJava8TEst {

	public static void main(String[] args) {
		System.out.println(isIsomorphic("egg", "add"));   // true
		System.out.println(isIsomorphic("foo", "bar"));   // false
		System.out.println(isIsomorphic("paper", "title"));// true
		System.out.println(isIsomorphic("abc", "dee"));   // false

		//System.out.println(isIsomorphicTest("add","egg"));

	}

	    public static boolean isIsomorphic(String s, String t) {
	        if (s.length() != t.length()) return false;

	        // Two hash maps for one-to-one mapping
	        Map<Character, Character> map1 = new HashMap<>();
	        Map<Character, Character> map2 = new HashMap<>();

	        for (int i = 0; i < s.length(); i++) {
	            char ch1 = s.charAt(i);
	            char ch2 = t.charAt(i);

	            // Check mapping from s → t
	            if (map1.containsKey(ch1) &&  map1.get(ch1) != ch2)  {
	                return false; // inconsistent mapping  
	            } else {
	                map1.put(ch1, ch2);
	            }

	            // Check mapping from t → s
	            if (map2.containsKey(ch2) && (map2.get(ch2) != ch1) ) {
	                  return false; // inconsistent mapping
	            } else {
	                map2.put(ch2, ch1);
	            }
	        }
	        return true;
	    }






	}


