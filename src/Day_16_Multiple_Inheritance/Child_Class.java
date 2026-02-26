package Day_16_Multiple_Inheritance;

public class Child_Class extends Parent_Class implements Interface_One, Interface_two {

	public void method_002() {
		System.out.println(a1+b1);
	}
	public void method_003() {
		System.out.println(a1+b1);
	}
	
	void method_001() {
		System.out.println(a1+b1);
	}
	
	
	public static void main(String[] args) {
		
		Child_Class objChild=new Child_Class();
		objChild.method_001();
		objChild.method_002();
		objChild.method_003();
		
		
		
	}

}
