package list_programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FIndCommonElement {

	public static void main(String[] args) {

		
		List<Integer> list1 = Arrays.asList(1,4,6,1,2,3);

		Set<Integer> set = new HashSet<>();
		List<Integer> common = list1.stream().filter(n->!set.add(n)).collect(Collectors.toList());
		System.out.println(common);

	}

}
