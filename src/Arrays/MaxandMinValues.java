package Arrays;

import java.util.Iterator;

public class MaxandMinValues {

	public static void main(String[] args) {

		/*
		 * assume first element of an array as min and max , store them in a containers
		 * 
		 * 
		 * 
		 * 
		 */
		
		
		int a[]= {50,20,60,25,10,33};
		int max=a[0];
		int min=a[0];
		
		
		for (int i = 1; i < a.length; i++) {
			
			if (a[i]>max) {
				max=a[i];
			}
			if (a[i]<min) {
				min=a[i];
			}
		}
	
		
		System.out.println(max + " "+ min);
	}

}
