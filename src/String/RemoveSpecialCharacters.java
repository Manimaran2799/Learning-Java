package String;

public class RemoveSpecialCharacters {

	public static void main(String[] args) {

		String in="^&*^^&^%^&%^*^&*^&@#$%^&*(*&^% java jerry phyton paambhu ()()()()";
		
		System.out.println(in.replaceAll("[^a-zA-Z0-9 ]", ""));
	}

}
