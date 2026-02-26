package String;

public class String_Rotation {

	public static void main(String[] args) {

		String s1 = "maran";
		String s2 = "raman";

		String s3 = s1 + s1;

		if (s1.length() == s2.length()) {

			if (s3.contains(s2)) {
				System.out.println("s2 is rotation of s1 ");
			} else {

				System.out.println("s2 is not rotation of s1");
			}
		}
	}

}
