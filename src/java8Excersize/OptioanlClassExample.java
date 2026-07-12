package java8Excersize;

import java.util.Optional;

public class OptioanlClassExample {

	public static void main(String[] args) {

		
		String str= null;
		Optional<String> value = Optional.ofNullable(str);
		
		System.out.println(value.isPresent());
	}

}
