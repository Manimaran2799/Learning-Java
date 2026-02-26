package String;

public class ReverseString {

	public static void main(String[] args) {

		
		String s1="ViratKohli";
		
		String rev="";
		
		System.out.println("Before Reverse : "+s1);
		
		for (int i = s1.length()-1; i >=0; i--) {
			
			rev=rev+s1.charAt(i);
		}
		
	}

}
