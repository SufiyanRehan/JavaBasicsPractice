package list_programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


//👉 For primitive arrays, you use Arrays.sort().
//👉 For lists, the most common ways are Collections.sort() and list.sort().

public class SortListBothAscDesc {

    public static void main(String[] args) {

        List<String> newList= Arrays.asList("AAAA","ZZZ","Abudul","Momin","Sufiyan","Rehan");
        //Asceding order Tradtional Approch
        Collections.sort(newList);
        System.out.println("Asceding order "+newList);
        System.out.println();

        //In descending Order Tradtional Approch
        Collections.sort(newList,Collections.reverseOrder());
        System.out.println("In descending Order"+newList);
        System.out.println();


        //Using Java8


        newList.sort(Comparator.naturalOrder());  // Ascending
        newList.sort(Comparator.reverseOrder());  // Descending

        newList.sort(Comparator.naturalOrder());
        System.out.println("Ascending Order Using Java8"+newList);
        System.out.println();

        newList.sort(Comparator.reverseOrder());
        System.out.println("Dscending oreder Using Java8"+newList);


    }
}
