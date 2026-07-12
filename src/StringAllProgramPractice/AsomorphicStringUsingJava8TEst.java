package StringAllProgramPractice;

import java.util.HashMap;
import java.util.Map;

public class AsomorphicStringUsingJava8TEst {



	    public static boolean isIsomorphic(String s, String t) {
	        if (s.length() != t.length()) return false;

	        // Two hash maps for one-to-one mapping
	        Map<Character, Character> mapST = new HashMap<>();
	        Map<Character, Character> mapTS = new HashMap<>();

	        for (int i = 0; i < s.length(); i++) {
	            char ch1 = s.charAt(i);
	            char ch2 = t.charAt(i);

	            // Check mapping from s → t
	            if (mapST.containsKey(ch1) &&  mapST.get(ch1) != ch2)  {
	                return false; // inconsistent mapping  
	            } else {
	                mapST.put(ch1, ch2);
	            }

	            // Check mapping from t → s
	            if (mapTS.containsKey(ch2) && (mapTS.get(ch2) != ch1) ) {
	                  return false; // inconsistent mapping
	            } else {
	                mapTS.put(ch2, ch1);
	            }
	        }
	        return true;
	    }


		public static boolean isIsomorphicTest(String s2,String s3){
			if(s2.length()!=s3.length()){
				return false;
			}
			Map<Character,Character>map1=new HashMap<>();
			Map<Character,Character>map2=new HashMap<>();
			for(int i=0;i<s2.length();i++){
				char c2=s2.charAt(i);
				char c3=s3.charAt(i);

				if(map1.containsKey(c2)&&map1.get(c2)!=c3){
					return  false;
				}else{
					map1.put(c2,c3);
				}
				if(map2.containsKey(c3)&&map2.get(c3)!=c2){
					return false;
				}else{
					map2.put(c3,c2);
				}
				return true;
			}
return false;
		}



	    public static void main(String[] args) {
	        System.out.println(isIsomorphic("egg", "add"));   // true
	            System.out.println(isIsomorphic("foo", "bar"));   // false
	        System.out.println(isIsomorphic("paper", "title"));// true
	        System.out.println(isIsomorphic("abc", "dee"));   // false

			System.out.println(isIsomorphicTest("add","egg"));

	    }
	}


