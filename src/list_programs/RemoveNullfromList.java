package list_programs;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class RemoveNullfromList {

	
	public static void main(String[] args) {
        List<String> names = Arrays.asList("Java", null, "Python", null, "C++");
        System.out.println("Before Remove Null values: " + names);
        
        List<String> withoutNull = names.stream().filter(Objects::nonNull).collect(Collectors.toList());
        System.out.println("After Remove Null values: " +withoutNull);
	}
}
