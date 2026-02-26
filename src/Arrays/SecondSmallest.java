package Arrays;

public class SecondSmallest {

	public static void main(String[] args) {
		int arr[] = { 55, 34, 54, 12, 33, 23, 77 };

		int min1;
		int min2;

		if (arr[0] < arr[1]) {
			min1 = arr[0];
			min2 = arr[1];
		} else {
			min1 = arr[1];
			min2 = arr[0];
		}
		
		for (int i = 2; i < arr.length; i++) {
			if (arr[i]<min1) {
				
				min2=min1;
				min1=arr[i];
			} else if (arr[i]<min2){
				min2=arr[i];
			}
		}
		
		System.out.println("second smallest number is :"+ min2);
	}

}
