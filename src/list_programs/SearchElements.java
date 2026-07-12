package list_programs;

import java.util.Arrays;
import java.util.List;

public class SearchElements {

	public static void main(String[] args) {
		
		List<String> cities = Arrays.asList("Mumbai", "Delhi", "Pune");
		
		String target ="Mumbai";
		
		if(target.contains("Mumbai")) {
			System.out.println(target+"Found");
		}
		else {
			System.out.println("Target Not found");
		}
	}
}
