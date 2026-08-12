package NewJava8_Practice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FilterOperations {
    public static void main(String[] args) {
        //Problem 1: Find Even Numbers
        List<Integer> list = Arrays.asList(10, 15, 20, 25, 30, 35,55,90,80,75,0,2,4,1);
        List<String> list1 = Arrays.asList("Java", null, "Spring", null, "Boot","AdvancedSpring");
        List<String> list2 = Arrays.asList("Java","Spring", "Spring","JavaMicroservice" ,"Boot","AdvancedSpring");

        List<Integer> evenNumbers=list.stream().filter(i->i%2==0).collect(Collectors.toList());
        //System.out.println("Even Numbers"+evenNumbers);

        //Even Odd Both are calculate in same program
//
        Map<Boolean,List<Integer>> evenOddNumbers= list
                .stream().collect(Collectors.partitioningBy(i->i%2==0));



        System.out.println("Even NUmbers"+evenOddNumbers.get(true));
        System.out.println("Odd Numbers"+evenOddNumbers.get(false));

        //Problem 3: Find Numbers Greater Than 50
        List<Integer> greaterNumbers= list.stream().filter(i->i>50).collect(Collectors.toList());
        System.out.println("Greatre Numbers with 50"+greaterNumbers);


        //Problem 4: Remove Null Values
        List<String> removeNull = list1.stream().filter(Objects::nonNull).collect(Collectors.toList());
        System.out.println("Remove Null Values"+removeNull);

        //Problem 10: Find Strings Longer Than 5 Characters
        List<String> longerstring= list2.stream().filter(s->s.length()>5).collect(Collectors.toList());
        System.out.println("String length 5"+longerstring);

        //Second Highest Number
        Integer secondHighestNumber =list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println("Second Hightest NUmber is "+secondHighestNumber);

        //find Max NUmber
        Integer maxNumber = list.stream().max(Integer::compareTo).orElse(null);
        System.out.println("Max Number"+maxNumber);

        //Q29. Find Strings Starting with A
        list2.stream().filter(s->s.startsWith("A")).forEach(System.out::println);

        //Q42. Count Frequency of Elements
        //Map<String ,Long> map = list2.stream().map();

       // 41. Find the Second Highest Number in an Array
        int[] arr = {10, 20, 30, 50, 40, 50};

        Integer secondHigest = Arrays.stream(arr).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println("Second Hieghes"+secondHigest);

        //✅ 1. Longest word using Java 8 Streams
        String str = "Java Stream API is powerful and expressive";

        String longWord = Arrays.stream(str.split(" "))
                .max(Comparator.comparingInt(String::length)).orElse("");
        System.out.println("Longest String is "+longWord);

        //String str = "java spring java kafka spring java";
        String str1 = "java spring java kafka spring java";
        Map<String,Long> countWords= Arrays.stream(str1.split("\\s+")).
                collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println("Words Counting"+countWords);

        System.out.println();
        System.out.println();
        //6. How do you find the last element from a list?
          Integer no= list.stream().sorted(Comparator.reverseOrder()).findFirst().orElse(null);
        System.out.println("Last Element is "+no);




        //Problem 18: Split Sentences into Words
        List<String> sentences = Arrays.asList(
                "Java Spring Boot",
                "Microservices Kafka"
        );
        List<String> onelist= sentences.stream()
                .flatMap(s->Arrays.stream(s.split("")))
                .collect(Collectors.toList());

        //
        List<Integer> list12 = Arrays.asList(1,2,3,2,4,5,1);
        Set<Integer> duplicateset= list12.stream().collect(Collectors.toSet());
        System.out.println("Remove Duplicate Elements "+duplicateset);

        //Q15. Sum of Numbers
        int sum = list12.stream().reduce(0,Integer::sum);
        System.out.println("Sum of Number Using Reduce " + sum);
    }

}
