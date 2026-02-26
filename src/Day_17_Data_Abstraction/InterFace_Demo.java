package Day_17_Data_Abstraction;





interface Dummy{
	//can able to create final & static variables
	//can able to create abstract methods, default methods 
	//generally methods inside interface will be public
	void methodAbstract();
	
	static int a=10;
	final int b=20;
	
	default void method_001() {
		System.out.println("default Method_001 from interface");
	}
		static void Method_003() {
		System.out.println("Static method from Dummy");	
		}

	
	
	
	
}

public class InterFace_Demo implements Dummy {

	
	public void methodAbstract() {
		System.out.println("Implemented body for abstract method");
	}
	
	void method_002() {
		
		System.out.println("Implemented body for method_002");
	}
	public static void main(String[] args) {
	
		Dummy objD=new InterFace_Demo();
		//InterFace_Demo ObjDemo=new InterFace_Demo();
		//ObjDemo.method_002();
		//ObjDemo.methodAbstract();
		//objD.Method_003();
		
		
	}

}
