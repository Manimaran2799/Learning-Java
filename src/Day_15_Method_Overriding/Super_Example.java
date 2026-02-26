package Day_15_Method_Overriding;


class Super_One{
	
	String Emp_Name="Deva";
	
	void EMP_Details() {
		System.out.println("Deva is Coolie");
	}
	
	
	
}

class Super_Two extends Super_One{
	
	String Emp_Name="Suriya";
	
	void EMP_Details() {
		super.Emp_Name="SuperStar";
		System.out.println(super.Emp_Name);
		System.out.println("Suriya is gangster");
	}
}
public class Super_Example {

	public static void main(String[]args) {
		
		Super_Two s2=new Super_Two();
		s2.EMP_Details();
	}
}
