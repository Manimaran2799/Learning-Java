package Arrays;

public class MovingZeroestooneEnd {

	public static void main(String[] args) {

		int arr[] = { 0, 0, 12, 45, 43, 0, 36, 28 };

		int nonzero = 0;
		int zero = 0;

		while (nonzero < arr.length) {

			if (arr[nonzero]!= 0) {
				int temp = arr[nonzero];
				arr[nonzero] = arr[zero];
				arr[zero] = temp;
				nonzero++;
				zero++;
			}

			else if (arr[nonzero] == 0) {
				nonzero++;
			}

		}
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}
	


}
