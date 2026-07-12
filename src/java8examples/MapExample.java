package java8examples;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;

public class MapExample {

	public static void main(String[] args) {

		
		 HashMap<String,String> hm=new HashMap();
		 hm.put("A","LL");
		 hm.put("B",null);
		 hm.put("A",null);   
		 hm.put(null,"lll");
		 hm.put("A","TTTT");
		 hm.put("E","EEE");
		
		 System.out.println(hm);
		 
	        Hashtable<String, Integer> hashtable = new Hashtable<>();

	        hashtable.put("M",1);
	        hashtable.put("B", 2);
	        hashtable.put("V", 3);
	        
	       // System.out.println(hashtable);
	        
	        HashSet<String> set=new HashSet();  
	        set.add(null);    
	           set.add("aad");   
	           set.add("aad"); 
	           set.add(null);   
	           set.add(null);  
	           set.add("Five"); 
	           Iterator<String> i=set.iterator();  
	           while(i.hasNext())  
	           {  
	         //  System.out.println(i.next());  
	           }  
	}

}
