package Arrays_examples;

import java.util.Arrays;
import java.util.Collections;

public class SortArrayBothAsceAndDesc {

    public static void main(String[] args) {

        int[] numbers = {5, 2, 9, 1};
        System.out.println("Original Array of Numbers"+Arrays.toString(numbers));
        System.out.println();

        // Ascending order
        Arrays.sort(numbers);
        System.out.println("AscendingOrder Using traditional "+Arrays.toString(numbers)); // [1, 2, 5, 9]

        // Descending
        Integer[] newDesc=new Integer[numbers.length];
        for(int i=0;i<numbers.length;i++){
            newDesc[i]=numbers[i];
        }
        Arrays.sort(newDesc,Collections.reverseOrder());
        System.out.println("DescendingOrder Using traditional "+Arrays.toString(newDesc));
        System.out.println();

        //Using Java8

        // Ascending
        int[] sorted = Arrays.stream(numbers).sorted().toArray();
        System.out.println("AscendingOrder Using Java8 " +Arrays.toString(sorted));

        // Descending
        int[] desc = Arrays.stream(numbers)
                .boxed()
                .sorted((a, b) -> b - a)
                .mapToInt(i -> i)
                .toArray();

        System.out.println("DescendingOrder Using Java8 "+Arrays.toString(desc));


    }
}
