package Day_10_Class_Objects;

public class Constructor {

	//variables
	String name;
	int Age;
	long MobileNumber;
	String Gender;
	
	//methods
	void print(String ab,int b){
		System.out.println(name+" "+Age+" "+MobileNumber+" "+Gender);
	}
	
	//Default Constructor
	Constructor() {
		System.out.println("Hi, hello i am default-Constructor");
	}
	
	Constructor(String Name,int A,Long Mobile,String Sex){
		name=Name;
		Age=A;
		MobileNumber=Mobile;
		Gender=Sex;
	}
	
	void print(int a) {
		System.out.println("Hi hello");
	}
	
	public static void main(String[]args) {
		Constructor c=new Constructor();
		Constructor c1=new Constructor("RomanReigns",25,344343344343l,"Male");
		c1.print(5);
	}
}
