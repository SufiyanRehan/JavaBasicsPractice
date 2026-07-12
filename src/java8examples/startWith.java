package java8examples;

import java.util.stream.Stream;

public class startWith {

	public static void main(String[] args) {

		
		Stream<String> stream = Stream.of("Java", "Python", "C++","JJ","Jasper","Jdk","JSP");
		stream.filter(s->s.startsWith("J")).forEach(System.out::println);
	}

}
