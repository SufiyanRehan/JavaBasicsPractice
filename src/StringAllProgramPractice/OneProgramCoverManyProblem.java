package StringAllProgramPractice;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OneProgramCoverManyProblem {

    public static void main(String[] args) {

        String str= "Programming";

        //find the count of  characteres

        Map<Character,Long> charCount = str.chars()
                                            .mapToObj(c->(char)c)
                                            .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
                                        //            .entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);


        Map<Character,Long> count=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println("Count of each character"+count);
        System.out.println("Count of each character"+charCount);



    }

}
