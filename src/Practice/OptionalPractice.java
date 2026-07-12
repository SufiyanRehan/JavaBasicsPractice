package Practice;

import java.util.Optional;

public class OptionalPractice {

	public static void main(String[] args) {
		
		String str1= "yes";
		String str2 = null;
		
//		if(str2.equals(str1)) {
//			System.out.println("Matched");
//		}else {
//			System.out.println("Not matched");
//		}
		
		boolean isEqual = Optional.ofNullable(str2).map(s->s.equals(str1)).orElse(false);
		
		if(isEqual) {
			System.out.println("Matched");
		}else {
			System.out.println("NotMatched");
		}
		
		
	}
}
