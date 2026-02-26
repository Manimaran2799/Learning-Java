package Day_12_PolyMorphism;

import java.lang.reflect.Method;

public class Method_OverLoading {

	String Name;
	String Weight;
	String ID;
	
	
	
	void weightCalculation(String Name, String weight){
	
	this.Name=Name;
	Weight=weight;
		
	System.out.println(Name+ " "+Weight);
	}
	
	void weightCalculation(String ID,String Name,String weight){
		this.ID=ID;
		this.Name=Name;
		Weight=weight;
		System.out.println(Name+" "+ID+" "+Weight);
		
	}
	
	
	public static void main(String[] args) {
		Method_OverLoading m=new Method_OverLoading();
		m.weightCalculation("Batista", "125kg");
		m.weightCalculation("22","Cena", "275lbs");

	}

}
