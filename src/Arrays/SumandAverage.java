package Arrays;

public class SumandAverage {

	public static void main(String[] args) {

		/*
		 * logic :add one after another elements 
		 * simply create container and using for loop add elements one after another
		 * average : divide the sum by using total number of the elements of an array
		 * 
		 */
		
		int a[]= {5,6,7,3,2,1};
		
		
		int sum=0;
		
		for (int i = 0; i < a.length; i++) {
			sum=sum+a[i];
		}
		
		System.out.println("sum of an array : "+ sum);
		System.out.println("Average of an array :" + sum/a.length);
	
	}

}
