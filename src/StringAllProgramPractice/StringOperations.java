package StringAllProgramPractice;

public class StringOperations {
	public static void main(String[] args) {
		String str= "Java Programming";
		
		str.length();  // 16
		System.out.println("length Is "+str.length());
		
		System.out.println(" CharAt " + str.charAt(0));
	
		//Replace 
		System.out.println("Before Reaplce ="+ str);
		
		System.out.println("After Replce String= " +str.replace("Java", "Python"));
		System.out.println();
	
		//Remove space 
		System.out.println("Trim for Remove space "+ str.trim());
		
		str =str.concat(" Is Aweesome");
		System.out.println("Concat String "+str);
		
	}

}
