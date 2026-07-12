package StringAllProgramPractice;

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
        System.out.println(""+charCount);



    }

}
