package StringAllProgramPractice;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class SortString1 {
    public static void main(String[] args) {

        String str="programmingl" ;
        System.out.println("Original String = "+str);

        char[] chars= str.toCharArray();
        Arrays.sort(chars);
        String ascedingOrderSorted=new String(chars);
        System.out.println("Sort in Ascending Order = "+ascedingOrderSorted);


        //IN descending order
        Character[] charss= new Character[str.length()];
        for (int i = 0; i < str.length(); i++) {
            charss[i] = str.charAt(i);
        }
        Arrays.sort(charss, Collections.reverseOrder());
        StringBuilder sb = new StringBuilder();
        for (char c:charss){
            sb.append(c);
        }
        System.out.println("descending order traditional way =  "+sb.toString());
        System.out.println();

        //Another best way for descnding order
        Arrays.sort(chars);
        String descending = new StringBuilder(new String(chars)).reverse().toString();
        System.out.println("Descending Oder Best way++: " + descending);



    }
}
