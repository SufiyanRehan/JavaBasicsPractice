package java8Excersize;

import java.util.Arrays;
import java.util.List;

public class reduceMEthod {
    public static void main(String[] args) {
        List<Integer>  numbers= Arrays.asList(10,10,5,10);
        int sum = numbers.stream().reduce(0,Integer::sum);
        System.out.println("sum is "+sum);
        int sum2= numbers.stream().reduce(-1,Integer::sum);
        System.out.println(""+sum2);

        List<Integer> list2 = Arrays.asList(50,100,200);
        int count = list2.stream().reduce(0,Integer::sum);
        System.out.println("Counting"+count);
    }
}
