package Stream_operations;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamOperations {

    public static void main(String[] args) {
        //Given a list of integers, find out all the numbers starting with 1 using Stream functions.

        List<Integer> list = Arrays.asList(3,4,10,99,4,3,52,60,18,0,101,94,52,19,17,60);
        System.out.println("Our Main List"+list);
        List<Integer> numbers = list.stream().filter(i->i.toString().startsWith("1")).collect(Collectors.toList());
        //System.out.println(numbers);

        //find duplicates in list and print
        Set<Integer> duplcateSet = new HashSet<>();
        List<Integer> duplicateNumebrs = list.stream().filter(x->!duplcateSet.add(x)).collect(Collectors.toList());
        System.out.println("Duplicate Numebrs"+duplicateNumebrs);

        //remove Duplciate NUmbers from list and print it
        Set<Integer>  removeDuplicate = new HashSet<>();
        List<Integer> removeDuplciateNumber= list.stream().filter(x->removeDuplicate.add(x)).collect(Collectors.toList());
        System.out.println("After Removing Duplciate Number from list"+removeDuplciateNumber);

    }
}
