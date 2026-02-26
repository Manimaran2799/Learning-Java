package Day_13_Static;

public class Behaviors_Static_NonStatic {

	
	
	static String name="Manimaaran";
	static String ID="CR-241";
	int a=12345;
	
	
	void nonStatic() {
		System.out.println("Hi hello i am non-static methods");
		System.out.println(ID);
		Static(10);
		
	}
	
	static void Static(int a) {
		System.out.println("Hi Hello i am static method");
	}
		
	
	
	public static void main(String[] args) {
	
		//System.out.println(name);
		//Static(5);
		
		Behaviors_Static_NonStatic bas=new Behaviors_Static_NonStatic();
		System.out.println(bas.a);
		
		bas.nonStatic();
		
	}

}
