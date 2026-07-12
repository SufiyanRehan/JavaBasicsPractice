package list_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FIndCommonfromTwoList {

	

public static void main(String[] args) {
	// TODO Auto-generated method stub
			 List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
		        List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);

		        
		        List<Integer> common = list2.stream().filter(list1::contains).collect(Collectors.toList());
		        System.out.println(common);

		        List<Integer> list3 =list1.stream().filter(list2::contains).collect(Collectors.toList());
		        System.out.println(list3);
		        
		        
		        
		        //List<Integer> lsit3 = list2.stream().filter()
}
}
