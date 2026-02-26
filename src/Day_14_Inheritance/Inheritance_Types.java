package Day_14_Inheritance;

class Single_Inheritance {
	
	int a;
	String MD;
	void test1(String MD) {
		
		this.MD=MD;
		System.out.println(MD);

}
}
 class ClassB extends Single_Inheritance {
	
	
	 int b;
	 void test2() {
		 System.out.println("Hi hello i am Class B method");
	 }
	
 }
 
 class ClassC extends ClassB{
 
	 int c;
	 void test3() {
		 System.out.println(c);
	 }
 }

public  class Inheritance_Types {

	public static void main(String[] args) {

		ClassC c=new ClassC();
		c.a=300;
		c.test1("Ilayaraja");
		c.b=200;
		c.test2();
		
		
		ClassB b=new ClassB();
		b.a=100;
		System.out.println(b.a);
		
		
	}

}


