package javaCollections;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

//One null key allowed if u give multiple null value then it will override latest value for key .
//Duplicate key not allowed if u give then it will take latest values and overirde it. not giving any error.
//Multiple Null values are allowed
public class MapExample {

	public static void main(String[] args) {

		 	HashMap<Integer,String> hashMap = new HashMap<>();
		 	hashMap.put(1,"One");
		 	hashMap.put(2,"two");
		 	hashMap.put(3,"three");
		 	hashMap.put(3,"three3");
		 //	hashMap.put("three123","three123");
		 	hashMap.put(null,"someNullValue");
		 	hashMap.put(null,null);
		 	hashMap.put(1,null);
		 	hashMap.put(12,null);
		 	hashMap.put(13,null);
		 	System.out.println("Map::"+hashMap);
		 	
		 	System.out.println("");
		 	Collection<String> list = hashMap.values();
		 	
		 	//To print key and value 
		 	for (Integer value: hashMap.keySet()) {
		 		System.out.println("key= "  + value + " value= "+ hashMap.get(value));
		 	}
	}

}
