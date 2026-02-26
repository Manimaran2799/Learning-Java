package Collections;

import java.util.LinkedHashSet;

public class LinkedHashset {

	public static void main(String[] args) {

		/*
		 * combination of Linkedlist and HashSet when ? need: doesnot allows duplicates
		 * and insertion order maintained underlying Datastructure : HashTable
		 * LinkedList UDS---> how and where the data's are stored in Objects
		 * 
		 */

		LinkedHashSet ls = new LinkedHashSet();

		ls.add(100);
		ls.add("String");
		ls.add('B');
		ls.add("JeniFer");
		ls.add(true);

		ls.add("Kiran rathod");

		System.out.println(ls);

		// addAll
		LinkedHashSet ms = new LinkedHashSet();

		ms.addAll(ls);

		System.out.println(ms);

		// clear
		ms.clear();
		System.out.println(ms);

		ls.remove(100);
		System.out.println("After Removing :  " + ls);

	}

}
