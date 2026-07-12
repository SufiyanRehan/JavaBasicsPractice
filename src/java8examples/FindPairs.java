package java8examples;

import java.util.HashSet;
import java.util.Set;

public class FindPairs {
    public static void main(String[] args) {
        int[] arr={3,4,5,3,2,7,8,1};
        int target =9;

        Set<Integer> set = new HashSet<>();

        for(int num :arr){
            int j= target-num;
            if(set.contains(j)){
                System.out.println("pairs is : "+ j +","+num);
            }
            set.add(num);

        }
            }
}
