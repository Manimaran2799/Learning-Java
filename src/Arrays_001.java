
public class Arrays_001 {

	public static void main(String[] args) {

		/*
		 * Declaration
		 * initialization---->if no values has been 
		 * adding elements
		 * accessing single element
		 * multiple elements
		 */
		
		
		//storing or holding multiple elements of single datatype 
		
		
		//approach -1
		//int[] num=new int[6];//declaration
		//int []num= {}; //array index out of box exception
		
		
		//approach-2
		int [] num= {10,20,30,40,50};
		
//		//adding elements
//		num[0]=100;
//		num[1]=200;
//		num[2]=300;
//		num[3]=400;
		
		
		//accessing single element
		System.out.println(num[2]);
		
		//getting length of the array
		
		System.out.println("Length of the array :"+ num.length);
		
		//accessing or reading multiple elements
		for (int i = 0; i < num.length; i++) {
			
			System.out.println(num[i]);
		}

		//enhanced For loop
		
		for (int i : num) {
			System.out.println(i);
		}
	}

}
