package NewJava8_Practice;

import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;

public class MapOperations {
    public static void main(String[] args) {
        // Problem 11: Convert Strings to Uppercase
        List<String> names = Arrays.asList("java","spring","boot","java","Spring");
        List<String> upperCase = names.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("String UpperCase"+upperCase);


        List<Integer> list = Arrays.asList(1,2,3,4,5,5,1,55,6,4,7,9,10,4,4,3);

        //Problem 15: Square Every Number
        List<Integer> squareNumber = list.stream().map(s->s*s).collect(Collectors.toList());
        System.out.println("Square of NUmbers "+squareNumber);

        //Count even number and square of number
       List<Integer> no = list.stream().filter(i->i%2==0).map(n->n*n).collect(Collectors.toList());
        System.out.println("EvenNumber and Square "+no);

        //Problem 16: Flatten a List of Lists
        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1,2,3),
                Arrays.asList(4,5),
                Arrays.asList(6,7,8)
        );
        System.out.println();
        System.out.println("**************");
        System.out.println("List Before Flat Map"+numbers);
        List<Integer> falttenList = numbers.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println("Flatter List after FlatMap"+falttenList);
        System.out.println("**************");

        //Distinct remove Duplicate from list
        System.out.println();
        System.out.println("Before removing Duplicate"+list);
        List<Integer> duplicateNumber =list.stream().distinct().collect(Collectors.toList());
        System.out.println("After Remove Duplicate Numbers"+duplicateNumber);


        //Problem 22: Remove Duplicate Strings
        System.out.println();
        System.out.println("**************");
        System.out.println("Before removing Duplicate Strings "+names);
        List<String> removeDuplicateString = names.stream().distinct().collect(Collectors.toList());
        System.out.println("After Removing Duplicate String "+removeDuplicateString);

        //Print Duplicate from list
        System.out.println();
        System.out.println("**********");
        Set<Integer> set = new HashSet<>();
        List<Integer> duplicateNumbers=list.stream().filter(num->!set.add(num)).collect(Collectors.toList());
        System.out.println("Duplicate Numbers Are "+duplicateNumbers);

    }
}
