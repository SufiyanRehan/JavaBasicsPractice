package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//class MyComparator implements Comparator<Integer>
//{
//	
//	public int compare(Integer I1, Integer I2) {
////			if(I1>I2) {
////				return -1;
////			}
////			else if(I1<I2) {
////				return 1;
////			}else {
////				return 0;
////			}
//		return (I1>I2)?-1:(I1<I2)?1:0;
//		
//	}
//	}
public class SortList {

	public static void main(String[] args) {
//List is using insertion order 
		
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(3);
		list.add(80);
		list.add(15);
		list.add(60);
		System.out.println("Before Sorting " + list);
		System.out.println("  ") ;
		//perform ascending order
		//Collections.sort(list);
		//System.out.println("sorting using sort Method " + list);
	//	Collections.sort(list,new MyComparator());
		//System.out.println("After Sort"+list);
		
		//if we use lambda then no need to use interface code so commentend all above MYcomparator code and lin 37

		Collections.sort(list,(i1,i2)->(i1<i2)?-1:(i1>i2)?1:0);
		System.out.println("Thisi is acseding order"+list);
		System.out.println("");
		//customize sorting order
		Collections.sort(list,(i1,i2)->(i1>i2)?-1:(i1<i2)?1:0);
		System.out.println("Descending order with Comapre Method"+list);
		System.out.println("After sort Descinding ordder using lamda " + list);
		
		
		List<String> names = Arrays.asList("Sufiyan", "Ahmed", "Zoya", "Mohd");
		names.sort(Comparator.reverseOrder());
		System.out.println("names"+names);

		//sort a string 
		
	}

}
