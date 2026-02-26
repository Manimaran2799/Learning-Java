package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ArrayList_Example {

	public static void main(String[] args) {

		// creating arraylist
		ArrayList<String> mylist = new ArrayList<String>();

		ArrayList<Integer> mylist1=new ArrayList<Integer>();
		// methods:
		// adding an elements
		mylist.add("Tiger");
		mylist.add(1, "Sugarmommy");
		mylist.add("Tiger");
		mylist.add("Mia Khalifa");
		mylist.add("Resmi Nair");
		mylist.add("Brandi Love");
		mylist.add("Johnny Sins");

		System.out.println(mylist);

		// get method

		System.out.println(mylist.get(2));

		System.out.println(mylist.indexOf("Tiger"));

		System.out.println(mylist.lastIndexOf("Tiger"));

		// adding one list to another list

		List<String> list1 = new ArrayList<String>();

		list1.addAll(mylist);

		System.out.println(list1);

		// clearing up the list

		list1.clear();

		// isEmpty --->to check whether list is empty or not
		System.out.println(list1.isEmpty());

		mylist.remove(4);
		System.out.println("After removing : " + mylist);

		// set method--->for updating or replacing the values on list using index or
		// someother etc..
		mylist.set(3, "GingerGarlic");
		System.out.println("After Modification : " + mylist);

		// Iteration
		System.out.println("----------------------------------");
		ListIterator<String> LT = mylist.listIterator();

		while (LT.hasNext()) {
			System.out.println(LT.next());

		}
		System.out.println("----------------------------------");
		while (LT.hasPrevious()) {
			System.out.println(LT.previous());

		}
		System.out.println("----------------------------------");
		Iterator<String> iterator = mylist.iterator();

		while (iterator.hasNext()) {
			System.out.println(iterator.next());

		}

	}

}
