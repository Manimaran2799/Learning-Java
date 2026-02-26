package Day_15_Method_Overriding;


class A{
	String Sound="LOL";
	void Display() {
		System.out.println(Sound);
		
	}
	
}

class B extends A{

	void Display() {
		System.out.println("maa");
		
	}
	
}

public class Method_Overriding {
	
		public static void main(String[] args) {
			B objb=new B();
			objb.Display();		
			System.out.println(objb.Sound);
			
		}

}
