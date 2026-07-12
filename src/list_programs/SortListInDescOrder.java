package list_programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortListInDescOrder {


	public static void main(String[] args) {
		
        List<String> names = Arrays.asList("Abbas", "Bob", "Alex", "Moin","Zara");
        
        names.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);

        //other way

	}
}
