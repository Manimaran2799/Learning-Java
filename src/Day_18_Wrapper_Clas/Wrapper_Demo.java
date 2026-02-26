package Day_18_Wrapper_Clas;

public class Wrapper_Demo {

	public static void main(String[] args) {
	
		
		String a="100";
		String b="1000000";
		String c="true";
		String d="Maara";
		String e="Batista";
		
		
		System.out.println(Integer.parseInt(a));
		System.out.println(Long.parseLong(b));
		System.out.println(Boolean.parseBoolean(c));
		System.out.println(Boolean.parseBoolean(e));
		//here Coverting String to Char is not possible
		
		
		//primitive to String
		
		int i=100;
		long l=15000000;
		char ch='A';
		boolean bool=true;
		
		
		System.out.println(String.valueOf(bool));
		System.out.println(String.valueOf(ch));
		System.out.println(String.valueOf(i));
		System.out.println(String.valueOf(l));
	

	}

}
