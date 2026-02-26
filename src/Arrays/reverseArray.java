package Arrays;

import java.util.Arrays;

public class reverseArray {

	public static void main(String[] args) {
		/*
		 * we need reverse the array by one end to another end use two containers to
		 * store the both the end array indexes
		 * 
		 * using while loop, restore and replace the elements
		 * loop will get stop when index points meets at middle 
		 */

		int arr[] = { 20, 10, 7, 22, 35 };
		System.out.println(" before reversal : " + Arrays.toString(arr));

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {
			int temp = arr[left];

			arr[left] = arr[right];
			arr[right] = temp;

			left++;
			right--;
		}

		System.out.println("after reversal : " + Arrays.toString(arr));
	}

}
