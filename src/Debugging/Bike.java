package Debugging;

public class Bike {
	
	String Bike_Modelname;
	String Bike_Brand;
	int Year;
	
	Bike(String Bike_Modelname){
		this.Bike_Modelname=Bike_Modelname;
//		
//		
//		
	}

	public void getBikeModel() {
		System.out.println(Bike_Modelname);
	}
	
	public void setBikebrand(String Bike_Brand) {
		this.Bike_Brand=Bike_Brand;
		System.out.println(Bike_Brand);
	}
	
	public void setYear(int Year) {
		this.Year=Year;
		System.out.println(Year);
	}
	
}
