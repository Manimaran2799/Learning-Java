package String;

public class String_Buffer_Builder {

	public static void main(String[] args) {

		System.out.println("String immutable");
		String str = new String("Vijay");

		System.out.println(str.concat("Antony"));
		System.out.println(str);
		// here eventhough string is modified or concat but it is not get updated bcoz
		// string is immutable
		// new obj is created instead overwritten

		StringBuffer sb = new StringBuffer("James");

		sb.append(" Cameron");
		System.out.println(sb);
		// here modification is done on same obj , where the literals is get overwritten

		// various methods
		// reverse
		System.out.println(sb.reverse());

		// replace
		System.out.println(sb.replace(0, 3, "abc"));

		// capacity
		System.out.println(sb.capacity());

		// charat
		System.out.println(sb.charAt(0));

		for (int i = 0; i < sb.length(); i++) {

			System.out.println(sb.charAt(i));
		}

		// delete
		System.out.println(sb.delete(0, 5));

		// substring
		System.out.println(sb.substring(0, 5));
		// insert
		System.out.println(sb.insert(0, "m"));
	}

}
