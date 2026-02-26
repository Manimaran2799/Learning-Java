package Day_18_Exception_Handling;

import java.util.Scanner;

public class Exception_Demo {

	public static void main(String[] args) {

		
		
		//Unchecked Exception
		Scanner s=new Scanner(System.in);
//		System.out.println("Enter number : ");
//		int a=s.nextInt();
//		
//		System.out.println(100/a);//if zerp throws arithmatic exception

	 
		int array []=new int[5];
		System.out.println("enter position");
		int position = s.nextInt();
		System.out.println("enter values");
		int values=s.nextInt();
		array[position]=values;
		System.out.println(array[position]);// if we enter more than range of index then system throws array index out of box exception
		
		
		
	}
	

}
