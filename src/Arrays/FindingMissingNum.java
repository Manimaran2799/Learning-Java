package Arrays;

public class FindingMissingNum {

	public static void main(String[] args) {

		/*
		 * logic: array should be in range of values can be in mixed order can be sorted
		 * or not find the sum of given array and find the sum of values using index
		 * with missed element sub them find the missed element
		 * range should be sequential order 
		 */

		int arr[] = { 10, 11, 12, 13, 15, 16 };

		int sum1 = 0;
		for (int i = 0; i < arr.length; i++) {
			sum1 = sum1 + arr[i];
		}

		System.out.println("sum of an actual :" + sum1);

		int sum2 = 0;
		for (int i = 10; i <= 16; i++) {
			sum2 = sum2 + i;
		}
		System.out.println(sum2 - sum1);

	}

}
