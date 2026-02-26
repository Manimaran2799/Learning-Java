package Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		int arr[] = { 55, 34, 54, 12, 33, 23, 77 };
		int max1;
		int max2;
		
		
		
		 max1=arr[0];
		
		for (int i = 1; i < arr.length; i++) {
			if(max1<arr[i])
			{
				max1=arr[i];
			}
		}
		System.out.println(max1);
		
//		// step 1 we need find the max 1 and max 2 value from first 2 array of element
//		if (arr[0] > arr[1]) {
//			max1 = arr[0];
//			max2 = arr[1];
//		} else {
//			max2 = arr[0];
//			max1 = arr[1];
//			
//
//		}
//
//		for (int i = 2; i < arr.length; i++) {
//
//			if (arr[i] > max1) {
//
//				max2 = max1;
//				max1 = arr[i];
//			}
//			else if (arr[i] > max2) {
//				max2 = arr[i];
//			}
//		}
//		System.out.println("second largest element : " + max2);
	}

}
