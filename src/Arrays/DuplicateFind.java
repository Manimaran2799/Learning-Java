package Arrays;

import java.util.HashSet;

public class DuplicateFind {

	public static void main(String[] args) {

		/*
		 * logic: we need to compare the one element with rest of the elements
		 * using 2 for loops
		 * if duplicate element is found break the loop
		 * 
		 */
	
		String arr[]= {"Beast","Tiger","Beast","Suplexx","Tiger","Kancha","Kancha","Beast"};
		
		
		for (int i = 0; i < arr.length; i++) {
			
			for (int j = i+1; j < arr.length; j++) {
				
				if (arr[i]==arr[j]) {
					System.out.println(arr[i] + " is Element is duplicated");
					break; 
				}
			}
		}

		
		HashSet<String> set1=new HashSet();
		
		HashSet<String> set2=new HashSet();
		
		
		
		for (String s : arr) {
			if (!set1.add(s)) {
				set2.add(s);			}
			
		}
		
		for (String D : set2) {
			System.out.println(D + "is duplicated");
		}
	}
	
	


	
	
}
