package Day_15_Method_Overriding;


class  One{
	
	final String Name="Batista";
	
		 void method_001() {
			System.out.println("this is method_001");
		}
	
}


class Two extends One{
	
	//String Name="Dave";
	//String Name="LOL";
	
	void method_001() {
		
		System.out.println(Name);
		System.out.println(super.Name);
		super.method_001();
		System.out.println("this is method _001 from class two");
	}
	void method_002() {
		System.out.println(super.Name);
	}
	
	
}
public class Final_Product_one {

	public static void main(String[] args) {

		
		Two t2=new Two();
		
		
		t2.method_001();
		
	}

}
