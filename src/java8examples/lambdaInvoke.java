package java8examples;

public class lambdaInvoke  implements MyInterface {

	public static void main(String[] args) {

	//	MyInterface inter = (a,b) -> System.out.println("The Sum is "+(a+b)); 
	//	inter.sum(10,20);
	
//	MyInterface i = (a,b)->System.out.println("Sum is "+(a+b));
	//i.sum(30, 40);
	
	lambdaInvoke l = new lambdaInvoke();
	l.thisIsDefaultMethod();
	MyInterface.thisIsStaticMethod();
	
	}

	
	

}
