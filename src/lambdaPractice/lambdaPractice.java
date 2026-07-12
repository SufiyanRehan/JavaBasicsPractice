package lambdaPractice;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class lambdaPractice  {

	public static void main(String[] args) {

	//Iterationg wiht lambda
	List<String> list = Arrays.asList("Java","Spring","lambda");
	//list.forEach( item-> System.out.println(item));
	
	//Filtering list with lambda
	List<String> list1 = Arrays.asList("Java","JasperReport","Lamda","Spring");
	List<String> filterdList = list1.stream().filter(s->s.startsWith("j")).collect(Collectors.toList());
	//System.out.println(filterdList);

		FunctionalInterfaceExample i = (a,b)->System.out.println("Additon:"+(a+b));
		i.add(5,10);


		FunctionalInterfaceExample in= (a,b)->System.out.println("Addition"+(a+b));
		in.add(15,18);

	}
	
	
}
