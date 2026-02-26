package String;

import java.util.Iterator;

public class Palindrome_or_not {

	public static void main(String[] args) {
		String expected="gog";
		
		String rev="";
		
		for (int i = expected.length()-1; i >=0; i--) {
			
			rev=rev+expected.charAt(i);
		}
		
		
		if (rev.equalsIgnoreCase(expected)) {
			System.out.println("It was palindrome");
		} else {
			System.out.println("it was not palindrome");
		}
	}

}
