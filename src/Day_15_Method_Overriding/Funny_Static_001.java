package Day_15_Method_Overriding;

class OneClass{
	
	static int Variable001=001;
	static void Method_001() {
		System.out.println("Summa Method_001");
	}
	
	
}

class TwoClass extends OneClass{

	void method_001() {
		OneClass.Variable001=005;//wwe can change variables
		System.out.println(OneClass.Variable001);
	
		
	}
	static void Method_001(int a) {
		
		System.out.println(a);
	}
	static void Method_001() {//method overriding is possible
		OneClass.Method_001();
		System.out.println("Summa Method_002");
	}
}

public class Funny_Static_001 {

	public static void main(String [] args) {
		TwoClass t2=new TwoClass();
		t2.Method_001(10);//overloading is possible
		t2.method_001();
		t2.Method_001();
		
		
		
	}
}
