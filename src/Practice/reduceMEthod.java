package Practice;

import java.util.Arrays;
import java.util.List;

public class reduceMEthod {
    public static void main(String[] args) {
        List<Integer>  numbers= Arrays.asList(10,10,5,10);
        int sum = numbers.stream().reduce(0,Integer::sum);
        System.out.println("sum is "+sum);
    }
}	
