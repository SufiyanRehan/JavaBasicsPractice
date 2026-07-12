package java8examples;

public interface MyInterface {

	
	//public void sum(int a ,int b);
	
	default void thisIsDefaultMethod() {
		System.out.println("Default Method");
		 }	
	
	
	
	static void thisIsStaticMethod()
    { 
        System.out.println("Static Method Executed"); 
    }
}
