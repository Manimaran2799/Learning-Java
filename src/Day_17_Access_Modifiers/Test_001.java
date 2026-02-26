package Day_17_Access_Modifiers;

public class Test_001 {
	
	
	
	//private variables
	private static int a=150;
	protected int number=1999;
	
	int b=200;// default components will be scope within packaga, classes within the package can able to access
	
	 void method_002() {
		System.out.println("This is default method");
	}
	
	private static void method_001() {
		System.out.println("this is private method");
	}
	
	public static void main(String [] args) {
		System.out.println(a);
		method_001();
		
	}

}
