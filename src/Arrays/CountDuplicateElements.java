package Arrays;

public class CountDuplicateElements {

	public static void main(String[] args) {

		/*
		 * logic: take one element from an array and compare it with rest of the
		 * elements of an array if it is repeated increase the count if count is more
		 * than 1 then mark it as duplicated
		 * 
		 * inorder to avoid the already visited j elements we use boolean array for
		 * making a mark
		 * 
		 * 
		 */

		String arr[] = { "Ball", "Ball", "new", "Tiger", "sheela", "Jordi", "Tiger", "Jerry ", "Banu" };
		boolean visited[] = new boolean[arr.length];// creating boolean array which is having the same length as int arr
		int count = 1;
		for (int i = 0; i < arr.length; i++) {

			if (visited[i] == true) {
				continue;// skips if i element is already visited
			}
			count = 1;
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j]) {

					count++;
					visited[j] = true;// marks if j element is visited
				}

			}

			if (count > 1) {
				System.out.println(arr[i] + " " + count);
			}
		}

	}

}
