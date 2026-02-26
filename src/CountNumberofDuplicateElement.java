
public class CountNumberofDuplicateElement {

	public static void main(String[] args) {

		String name[]= {"Triple H","John","Triple H","Kane","Kane","Rock","Randy"};
		
		
		String Expected="Triple H";
		
		int count=0;
		
		System.out.println("Duplicate Element : ");
		for (int i = 0; i < name.length; i++) {
			
			if (name[i]== Expected) {
				System.out.println();
				count++;
			}
		}
		
		
		System.out.println(Expected + ": "+ count);
	}

}
