package Day_12_Encapsulation;

public class Capsule_Obj {

	public static void main(String[] args) {

	Capsule cap=new Capsule();
	
	cap.setSID(123);
	System.out.println(cap.getSID());
	cap.setRegisterNum("ANNAUNIV123456");
	System.out.println(cap.getRegisterNum());
	cap.setDoB("27-12-1999");
	System.out.println(cap.getDoB());
	
	
		
	}

}
