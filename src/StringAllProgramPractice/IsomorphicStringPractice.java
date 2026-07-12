package StringAllProgramPractice;

import java.lang.reflect.MalformedParameterizedTypeException;
import java.util.HashMap;
import java.util.Map;

public class IsomorphicStringPractice {

    public static void main(String[] args) {
        System.out.println(isIsomorphic("add", "egg"));
        System.out.println(isIsomorphic("foo", "bar"));

//        System.out.println(checkIsomorphic("ssaa","ddaa"));

    }

    public static boolean isIsomorphic(String firstString, String secondString) {

        if (firstString.length() != secondString.length()) {
            return false;
        }
        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < firstString.length(); i++) {
            char char1 = firstString.charAt(i);
            char cha2 = secondString.charAt(i);

            if (map1.containsKey(char1) && map1.get(char1) != cha2) {
                return false;
            } else {
                map1.put(char1, cha2);
            }
            if (map2.containsKey(cha2) && map2.get(cha2) != char1) {
                return false;
            } else {
                map2.put(cha2, char1);
            }

        }
        return true;
    }
}



//    public static boolean isIsomorphic(String firstString,String secondString) {
//        if (firstString.length() != secondString.length()){
//            return false;
//    }
//        Map<Character,Character> firstMap= new HashMap<>();
//        Map<Character,Character> secondMap= new HashMap<>();
//
//        for(int i =0; i<firstString.length(); i++){
//            char ch1= firstString.charAt(i);
//            char ch2 = secondString.charAt(i);
//
//            if(firstMap.containsKey(ch1) && firstMap.get(ch1)!=ch2){
//                return false;
//            }else{
//                firstMap.put(ch1,ch2);
//            }
//
//            if(secondMap.containsKey(ch2) && secondMap.get(ch2)!=ch1){
//                return  false;
//            }else {
//                secondMap.put(ch2,ch1);
//            }
//
//        }
//        return true;
//    }
//

