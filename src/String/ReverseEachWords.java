package String;

public class ReverseEachWords {

	public static void main(String[] args) {

		String S1 = "god is love";
		// Split
		String[] words = S1.split(" ");
		// split the words from the string until the spaces and store them in String
		// Array

		String rev = "";

		for (String s : words)
		{

			String res = "";

			for (int i = s.length() - 1; i >= 0; i--) {
				res = res + s.charAt(i);
			}

			rev = rev + res + " ";
		}
		System.out.println(rev);

	}

}
