package StringAllProgramPractice;

public class StringPalindrom {

	
	public static void main(String[] args) {
		String str="madam";
		boolean stringPalindrom= str.equals(new StringBuilder(str).reverse().toString());
		System.out.println(""+stringPalindrom);
	}
}
