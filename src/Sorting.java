import java.util.Arrays;

public class Sorting {

	public static void main(String[] args) {

		int num[] = { 45, 17, 2, 1, 77, 33 };
		System.out.println("before sorting ");
		System.out.println(Arrays.toString(num));
		Arrays.sort(num);
		System.out.println("After sorting ");
		System.out.println(Arrays.toString(num));
		
		
		
		String str[]= {"Kaadhal Yaanai","Paanparakku","Jabbi anna","Dusky master","Rahul Chechi","rose milk sam","Mugayesh","Vinveli Vinay","Melon mommy","Jaman Babu","Johnny Sins"};
		System.out.println("before sorting");
		System.out.println(Arrays.toString(str));
	
		System.out.println("After Sorting");
		
		Arrays.sort(str);
		System.out.println(Arrays.toString(str));
	
	}

}
