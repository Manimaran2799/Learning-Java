package Day_15_Method_Overriding;





final class Test1 {
	
	
	final int a=200;
	
	final void m1() {
		System.out.println("hello");
	}
	
	
}

//class Test2 extends Test1{//we could not able to extend final class with sub class
	
//	void m1() {
//		System.out.println("m1 method from Test2");//we could not able to override final method
//	}
//	
	
//}



public class Final_Products {

	public static void main(String[] args) {
		
	//	Test2 t=new Test2();
	//	t.a=300;// we could not able to assign final variables
		
	//	System.out.println(t.a);

	}

}
