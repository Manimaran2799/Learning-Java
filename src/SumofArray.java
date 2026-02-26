import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.OptionalDouble;

public class SumofArray {

	/*
	 * logic is simple we need container using that we can add each array element
	 * ony by one
	 */
	public static void main(String[] args) {

		int a[] = { 99, 22, 45, 23, 34, 89 };

		int sum = 0;

		for (int i = 0; i < a.length; i++) {

			sum = sum + a[i];
		}

		System.out.println("sum of array is : " + sum);
		//Average of an array
		double avg = (double)sum/a.length;
		
		System.out.println("average of an array is : " +avg);
	

		//using inbuild method by Stream
		 sum=Arrays.stream(a).sum();
		System.out.println(" Sum of an Array : " +sum);
		
	OptionalDouble avg1 = Arrays.stream(a).average();
	System.out.println("Average of an array is : "+avg1);
		
	}

}
