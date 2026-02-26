package String;

public class ReverseString_preservingSpaceposition {

	public static void main(String[] args) {

		String str = "I am the Danger";

		// string -->character array
		char[] s1 = str.toCharArray();

		// new char array with length of s1 for transfering the characters from s1 to s2
		char[] s2 = new char[s1.length];

		// transfering the space character from s1 to s2 at same position

		for (int i = 0; i < s1.length; i++) {

			if (s1[i] == ' ') {
				s2[i] = ' ';
			}
		}

		int j = s2.length-1;

		for (int i = 0; i < s1.length; i++) {

			if (s1[i] != ' ') {

				if (s2[j] == ' ') {
					j--;
				}
				s2[j] = s1[i];

				j--;
			}
		}
		
		System.out.println(s2);

	}

}
