package Day_13_thisKeyword;

public class ThisKeyword {
	
	//class level variables
	String Player_Name="Markram";
	String Country="SouthAfrica";
	String Role="Batting Allrounder";
	
	String A;
	

	void IPL(String A) {
		String franchise_Team="LSG";
		System.out.println(Player_Name);
		System.out.println(franchise_Team);
		this.A=A;
	}
	
	void Print() {
		System.out.println(A);
	}
	
	public static void main(String[] args) {
		
		ThisKeyword th=new ThisKeyword();
		th.IPL("ABC");
		th.Print();
				
	}

}
