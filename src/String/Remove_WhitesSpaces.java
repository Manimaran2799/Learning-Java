package String;

public class Remove_WhitesSpaces {

	public static void main(String[] args) {

		String s1="Royal  Challengers  bengaluru  EE saala cup  namdhey";
		
		System.out.println(s1.replaceAll("\\s", ""));
	}

}
