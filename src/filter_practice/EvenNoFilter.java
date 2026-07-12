package filter_practice;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class EvenNoFilter {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,8,02,50,88,13,89,15,20,10);
        //Even Numbers
        List<Integer>evenNumbers= numbers.stream().filter(i->i%2==0).collect(Collectors.toList());
        System.out.println("EvenNumbers"+evenNumbers);
        System.out.println();

        List<Integer> oddNumbers = numbers.stream().filter(i-> i%2 != 0).collect(Collectors.toList());
        System.out.println("Odd Numbers"+oddNumbers);
        System.out.println();

        //filter No greatr than 10
        List<Integer> greaterNumber = numbers.stream().filter(n->n>10).collect(Collectors.toList());
            numbers.stream().filter(i->i>10).collect(Collectors.toList());
        System.out.println("No Greater than 10 is"+greaterNumber);
        System.out.println();

        //Filter non-empty strings
        List<String> words = Arrays.asList("Java", "", "Stream", "", "Filter");
        List<String> empty= words.stream().filter(s->!s.isEmpty()).collect(Collectors.toList());
        System.out.println("Non Empty Strings"+empty);
        System.out.println();

        //Remove NUll Values
        List<String> data = Arrays.asList("A", null, "B", null, "C");
        List<String> nonNullvalue= data.stream().filter(Objects::nonNull).collect(Collectors.toList());
        System.out.println(nonNullvalue);
        System.out.println();

        //Q7. Filter strings starting with "A"
        List<String> names = Arrays.asList("Abdullah", "Bob", "Ahmed", "David");
        List<String> startWithA=names.stream().filter(a->a.startsWith("A")).collect(Collectors.toList());
        System.out.println("Names Start with letter A:"+startWithA);
        System.out.println();

        //Q8. Filter strings ending with "s"
         List<String> result2 = Arrays.asList("Cats","Dog","Lions","Tiger");
        List<String> endWithS= result2.stream().filter(s->s.endsWith("s")).collect(Collectors.toList());
        System.out.println("End with S"+endWithS);
        System.out.println();

        //Q10. Filter duplicates (with distinct)
        System.out.println("Filter duplicates from 1,2,2,3,4,4,5");
        List<Integer> list = Arrays.asList(1,2,2,3,4,4,5);
        list.stream().distinct().forEach(System.out::print);



    }
}
