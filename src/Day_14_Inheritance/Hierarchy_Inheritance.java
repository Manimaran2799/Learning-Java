package Day_14_Inheritance;

class Bike{
	
	String quotes;
	void Test(String quotes) {
		
		this.quotes=quotes;
		System.out.println(quotes);
	}
	
	
}

class Bajaj extends Bike {
	String model;
	void Test2()
	{
		System.out.println(model);
		
	}
	
	
}

class Yamaha extends Bike{
	String model;
	void Test3()
	{
		System.out.println(model);
	}
}





public class Hierarchy_Inheritance {

	public static void main(String[] args) {
		
		Yamaha y=new Yamaha();
		
		y.Test("Speed King");
		
		Bajaj b=new Bajaj();
		b.model="Pulsar NS200";
		b.Test2();
		b.Test("Definitely male");
		

	}

}
