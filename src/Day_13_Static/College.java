package Day_13_Static;

public class College {

	
	String SName;
	String SID;
	static String CollegeName="AKKA University";

	College(String SName,String SID) {
	this.SName=SName;
	this.SID=SID;

	}
	
	void PrintStudentDetails()
	{
		System.out.println(SName + " "+SID+" "+CollegeName);
	}
	
}
