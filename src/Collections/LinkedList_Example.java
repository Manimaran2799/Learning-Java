package Collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedList_Example {

	public static void main(String[] args) {

		LinkedList li = new LinkedList();

		// first element
		li.addFirst("Jerry");
		li.addFirst(555);

		// adding an elements

		li.add(1, "Twinkle");// using index
		li.add(2, 34);
		li.add(3, "Mingle");
		li.add(4, 'F');
		li.add(5, true);
		li.add(6, "Mingle");
		li.add(7, 0.993f);
		System.out.println("Before update made : " + li);

		// last element
		li.addLast("Jungle");
		System.out.println("after updating an element : " + li);

		// remove
		li.remove(4);
		System.out.println("after deleting  4th element : " + li);
		// remove first
		li.removeFirst();
		// remove last
		li.removeLast();

		System.out.println("after removing first and last element : " + li);

		LinkedList list1 = new LinkedList();
		list1.add(0, "Jerry");
		list1.add(1, 23);
		list1.add(2, 23);
		list1.add(3, "Tom");
		list1.add(4, 'A');
		list1.add(5, 'B');

		// alternative for remove()
		list1.poll();

		list1.removeFirstOccurrence(23);
		list1.pollLast();

		System.out.println(list1);

	}

}
