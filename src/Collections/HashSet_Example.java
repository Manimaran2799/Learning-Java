package Collections;

import java.util.HashSet;
import java.util.Set;

public class HashSet_Example {

	public static void main(String[] args) {

		// Hashset
		Set hs = new HashSet();

		HashSet hs1 = new HashSet(5);

		HashSet hs2 = new HashSet(5, 70);

		hs.add(1);
		hs.add("Name");
		hs.add(1);
		hs.add("Mithran");
		hs.add('B');
		hs.add("lion");
		hs.add('B');

		System.out.println(hs);

		hs1.addAll(hs);

		hs1.add('l');
		hs1.add('K');
		hs1.add(false);
		hs1.add(true);
		hs1.add("King");
		System.out.println(hs1);

		hs1.clear();
		System.out.println("After clearing : " + hs1);

		hs2.addAll(hs);

		System.out.println(hs2.contains("Name"));
		System.out.println(hs2.containsAll(hs));

	}

}
