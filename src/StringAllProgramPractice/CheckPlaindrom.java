package StringAllProgramPractice;

public class CheckPlaindrom {

	public static void main(String[] args) {
		
		String str = "madam";
		boolean isPailendrom = str.equals(new StringBuilder(str).reverse().toString());
		System.out.println("String is palindrom : " + isPailendrom);
			
		//Traditonal approcah
		boolean isPalindrome =true;
		
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println("Is palindrome: " + isPalindrome);
	
	}
	
}
