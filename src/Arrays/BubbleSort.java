package Arrays;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {

		/*
		 * logic: compare one element with next after another element if a[j] is greater
		 * a[j+1] swap them continue the comparizon with next element
		 * 
		 * use 2 for loops : 1st :for phases 2nd : for comparison
		 * 
		 */

		int a[] = { 88, 33, 12, 44, 77, 99, 21 };

		System.out.println("before sorting : " + Arrays.toString(a));

		for (int i = 0; i < a.length - 1; i++) {
			for (int j = 0; j < a.length - 1; j++) {
				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}
			}

		}

		System.out.println("After sorting : " + Arrays.toString(a));
		System.out.println("Test Statement");
System.out.println("Test Statement");
		
	}

}
