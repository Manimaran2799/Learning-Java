
public class Count_DuplicatedElements {

	public static void main(String[] args) {

		String arr[] = { "Archana", "Maaran", "Manoj", "Pooja", "Maaran", "Archana", "Virat", "Virat" };
		

		System.out.println("Duplicate Element : ");
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			String expected = arr[i];
			for (int j = i+1; j < arr.length; j++) {

				if (expected == arr[j]) {
					count++;

				}
				
			}if (count > 0) {

				System.out.println(expected + " : " + count);
			}
			
		}

	}

}
