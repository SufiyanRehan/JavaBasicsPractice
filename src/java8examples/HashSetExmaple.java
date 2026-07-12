package java8examples;

import java.util.HashSet;

public class HashSetExmaple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 HashSet<String> cars = new HashSet<String>();
		    cars.add("Volvo");
		    cars.add("BMW");
		    cars.add("BMW");
		    cars.add("Ford");
		    cars.add(null);
		    cars.add(null);
		    cars.add(null);
		    cars.add("");
		    cars.add("");
		    cars.add("Mazda");
		    System.out.println(cars);
	}

}
