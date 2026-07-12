package java8Excersize;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8Practice {
    public static void main (String[] args){

        List<Integer> listOfIntegers = Arrays.asList(71, 18, 0,42, 21, 67, 32, 95, 14, 56, 87);
        //separet even odd numbers
		Map<Boolean, List<Integer>> evenOddMap =
						listOfIntegers.stream().collect(Collectors.partitioningBy(even->even%2==0,Collectors.toList()));
		System.out.println("Even Numbers: " + evenOddMap.get(true));
		System.out.println("Odd Numbers: " + evenOddMap.get(false));
		System.out.println();
		System.out.println("***********************");
		System.out.println();
		//Frequency of each Character in String
		
		String str= "mominsSuffiyaan";
		Map<Character, Long> frequencyCount=
				str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
			System.out.println("FrequencyCount is:"+frequencyCount);
			
    }
}
