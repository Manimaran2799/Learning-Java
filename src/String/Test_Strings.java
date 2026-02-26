package String;

import java.util.Arrays;

public class Test_Strings {

	public static void main(String[] args) {

		String s1 = "JohnCena";
		String s2 = new String("NewYork");

		// Concat
		System.out.println(s1.concat(s2));

		System.out.println(s1.concat("Kingdom"));

		System.out.println("Jerry".concat("Tom"));

		System.out.println("Tom".concat(s2));

		// Trim

		String s3 = "  Lucifer  ";
		System.out.println(s3.trim());

		// CharAt
		System.out.println(s3.trim().charAt(4));

		// Contains
		System.out.println(s3.contains("uci"));// case sensitive

		String s4 = new String("ManiMaaran");
		System.out.println(s4.contains("MaAran"));

		// equals and equalsignorecase
		System.out.println(s4.equals("ManiMaaran"));
		System.out.println(s4.equalsIgnoreCase("ManiMAaran"));

		// replace
		String s5 = "give up give up never give up";

		System.out.println(s5.replace('g', 'p'));

		System.out.println(s5.replace("up", "down"));

		// Substring
		String s6 = "BeastIncorner";
		System.out.println(s6.substring(1, 5));
		
		//Converting methods:
		System.out.println(s3.toUpperCase());
		
		System.out.println(s3.toLowerCase());
		
		//split
		
		String s7="beast123@gmail.com";
		String a[]=s7.split("@");
		
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(Arrays.toString(a));
		
		System.out.println(s6.length());		
		
	
	}

}
