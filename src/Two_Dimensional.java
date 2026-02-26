
public class Two_Dimensional {

	public static void main(String[] args) {

		/*
		 * 1.Declaration 2.Initialization 3.Finding Size of the array 4.Accessing the
		 * single element 5.Accessing the multiple element
		 */

//		
//		//approach -1
//		int num[][]=new int[3][3];
//		
//		num[0][1]=100;

		int num[][] = { { 100, 200, 300 }, { 400, 500, 600 }, { 700, 800, 900 }

		};
		System.out.println(num[0][1]);

		System.out.println("Size of Row : " + num.length);
		System.out.println("Size of column : " + num[0].length);

		for (int i = 0; i < num.length; i++) {

			for (int j = 0; j < num[i].length; j++) {
				System.out.print(num[i][j] + " ");
			}

			System.out.println();
		}
for (int b[] : num) {
	
	for (int x : b) {
		System.out.print(x+" ");
	}
	System.out.println();
}
	}

	

}
