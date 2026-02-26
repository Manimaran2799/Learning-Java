package String;

public class Longestword {

	public static void main(String[] args) {

		String S1="JohnCena is Wrestler";
		
		String[] words=S1.split(" ");
		String longest="";
		for (String str : words) {
			if (str.length()>longest.length() ) {
				longest=str;
			}
		}
		
		System.out.println(longest +" : "+longest.length());
	}

}
