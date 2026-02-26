.package String;

public class CountVowelsandConsonant {

	public static void main(String[] args) {

		String name="SriArchana";
		
		int vow=0;
		int con=0;
		for (char c : name.toLowerCase().toCharArray()) {
			
			if ("aeiou".contains(c+"")) {
				vow++;
			} else {
				con++;

			}
		}
		System.out.println("count of vowels : "+ vow + " count of consonent : "+con);
	}

}
