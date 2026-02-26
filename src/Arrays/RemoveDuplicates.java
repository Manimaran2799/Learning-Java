package Arrays;

import java.util.Arrays;

public class RemoveDuplicates {

	public static void main(String[] args) {

		int arr[] = { 2, 4, 6, 2, 8, 4, 10 };
		Arrays.sort(arr);
		System.out.println("Sorted elements");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

		int rd = 0;
		arr[rd] = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[rd] == arr[i]) {
				continue;
			} else if (arr[rd] != arr[i]) {
				rd++;
				arr[rd] = arr[i];

			}

		}
		System.out.println(" ");
		System.out.println("unique elements : " + " ");
		for (int i = 0; i < rd + 1; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
