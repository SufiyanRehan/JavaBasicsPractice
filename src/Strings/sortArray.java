package Strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class sortArray {
    public static void main(String[] args) {
        Character[] arr = {'h', 'e', 'l', 'l', 'o'};

        //Character[] result = reverse(arr);

        Character[] revers =rev(arr);
        //System.out.println(result);


    }

    private static Character[] rev(Character[] arr) {
        Arrays.sort(arr, Collections.reverseOrder());
        return arr;
    }

    private static char[] reverse(char[] arr) {
            int left =0;
            int right =arr.length-1;

            while(left<right){
                char temp =     arr[left];
                arr[left]= arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
        return arr;

    }




}
