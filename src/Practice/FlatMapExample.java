package Practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<List<Integer>> nestedList = Arrays.asList( Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5, 6) );
		List<Integer> flatList = nestedList.stream() .flatMap(List::stream) .collect(Collectors.toList()); 
		System.out.println(flatList);
	}

}
