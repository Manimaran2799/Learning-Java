package Day_15_Method_Overriding;


class Maaran{
	int a;
	
	void method1(int a) {
		this.a=a;
		System.out.println(a);}
	
}


class Mani extends Maaran{

	//String name;
	void method1(int a) {
		this.a=a;
		//this.name=name;
		System.out.println(a+" "+"Dave");
	} 
	
}

public class Demo_001 {

	public static void main(String[] args) {
		Mani m1= new Mani();
		m1.method1(100);
		

	}

}
