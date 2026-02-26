package Day_12_Encapsulation;

public class Capsule {

	//Datas
	private int SID;
	 private String RegisterNum;
	private String DoB;
	
	
	public int getSID() {
		return SID;
	}
	public void setSID(int sID) {
		SID = sID;
	}
	public String getRegisterNum() {
		return RegisterNum;
	}
	public void setRegisterNum(String registerNum) {
		RegisterNum = registerNum;
	}
	public String getDoB() {
		return DoB;
	}
	public void setDoB(String doB) {
		DoB = doB;
	}
	
////	Capsule(int SID,String RegisterNum,String DoB){
////		this.SID=SID;
////		this.RegisterNum=RegisterNum;
////		this.DoB=DoB;
////	}
//	void Cap(int SID,String RegisterNum,String DoB) {
//		this.SID=SID;
//		this.RegisterNum=RegisterNum;
//		this.DoB=DoB;
//	}
//	
//	void PrintMethod(){
//		System.out.println(SID);
//		System.out.println(RegisterNum);
//		System.out.println(DoB);
//	}
	
	
}
