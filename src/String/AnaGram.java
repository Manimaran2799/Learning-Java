package String;


import java.util.Arrays;
import java.util.Scanner;

public class AnaGram {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first string : ");
		String string1 = sc.next();
		System.out.println("enter the Second string : ");
		String string2 = sc.next();

		if (string1.length() != string2.length()){
			System.out.println("Not an Anagram");
			return;
		}

		char[] ch1 = string1.toCharArray();
		char[] ch2 = string2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if (Arrays.equals(ch1, ch2)) {
			System.out.println("It was Anagram");
		} else {
			System.out.println("given strings are not Anagram");
		}

	}

}
