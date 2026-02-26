package Day_10_Class_Objects;

public class Bike {
	
	//How to assign data's for variables:
	
	//variables--->class variables
	String BrandName;
	String ModelName;
	int ModelYear;
	String CC;
	
	//1.using Object reference 
	void print() {
		System.out.println(BrandName+" "+ModelName+" "+ModelYear+" "+CC);
	}
	
	//2.using Methods
	void SetBike(String brand,String Model,int Year,String cc) {
		
		BrandName=brand;
		ModelName=Model;
		ModelYear=Year;
		CC=cc;
	}
	
	//Using Constructor
	 Bike(String brand,String Model,int Year,String cc){//-->local variables
		BrandName=brand;
		ModelName=Model;
		ModelYear=Year;
		CC=cc;
		
	}

}
