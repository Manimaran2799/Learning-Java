package Day_12_PolyMorphism;

public class Constructor_Overloading {
	
	
	String Car_Brand;
	String Car_Model;
	double Price;
	
	 Constructor_Overloading() {
	
		 System.out.println("Hello, i am default constructer");
		 }
	 
	 Constructor_Overloading(String Brand,String Model,double pr){
		 Car_Brand=Brand;
		 Car_Model=Model;
		 Price=pr;
		 
		 
	 }
	
	 Constructor_Overloading(String Model,double pr,String Brand){
		 Car_Brand=Brand;
		 Car_Model=Model;
		 Price=pr;
		 
	 }
	
	void print(){
		System.out.println(Car_Brand +" "+Car_Model+" "+Price);
	}

}
