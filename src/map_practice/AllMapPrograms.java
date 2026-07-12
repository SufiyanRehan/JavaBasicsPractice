package map_practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AllMapPrograms {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(2, 3, 4, 5,9,8,15);
        // 25. Even/Odd mapping
        List<String> evenOdd = nums.stream()
                .map(n -> n % 2 == 0 ? "Even" : "Odd")
                .collect(Collectors.toList());
        System.out.println("Even/Odd: " + evenOdd);

        // 1. Convert a list of strings to UPPERCASE  and lowercase
        List<String> names = Arrays.asList("suFIyan", "ahmed", "muneeb","UmaimA");

        List<String> upperCaseNames= names.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("Names in Uppercase:"+upperCaseNames);

        List<String> lowerCase = names.stream().map(String::toLowerCase).collect(Collectors.toList());
        System.out.println("Names in lowerCase"+lowerCase);

        //Square of each number
        List<Integer> number = Arrays.asList(2, 3, 4, 5);
        List<Integer> squareNo = number.stream().map(n->n*n).collect(Collectors.toList());
        System.out.println("Square of Each No"+squareNo);

        // 11. Sentences → words
        List<String> sentences = Arrays.asList("Java Stream map", "is powerful");
        List<String> sentenceWord= sentences.stream().flatMap(s->Arrays.stream(s.split(" ")))
                .map(String::toLowerCase)
                .collect(Collectors.toList());
        System.out.println("SentenceToWord"+sentenceWord);


        //Integre to Binary String
        List<String> binaryString= number.stream().map(Integer::toBinaryString).collect(Collectors.toList());
        System.out.println("Bianry String"+binaryString);

        List<String> list11 = Arrays.asList("1fd", "44", "ghg", "fhg4", "88");

            List<Integer> numbers= list11.stream()
                    .filter(s->s.matches("\\d+"))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
    }



}
