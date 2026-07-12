package list_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeTwoListsAndRemoveDuplicates {

	
	public static void main(String[] args) {
		List<String> list1= Arrays.asList("Mumbai","Pune","Banglur","CNA");
		List<String> list2 =Arrays.asList("Mumbai","ADV","AUSTRLIA","PUNE","HYD");
		
		List<String> mergerList = Stream.concat(list1.stream(),list2.stream()).distinct().collect(Collectors.toList());
		System.out.println(mergerList);
	}
}
