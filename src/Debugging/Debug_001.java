package Debugging;

public class Debug_001 {

	public static void main(String[] args) {
		
		int a=10;
		int b=8;
		int Sum = Add(a, b);
		System.out.println("Sum of the value : "+ Sum);

	}

	public static int Add(int firstvalue,int secondvalue) {
		
		int value=firstvalue+secondvalue;
		
		return value;
	}
}
