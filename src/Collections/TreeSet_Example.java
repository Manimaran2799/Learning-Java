package Collections;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSet_Example {
	
	/*
	 * add() ,first(),last(),ceiling(),floor(),higher(),lower()
	 * 
	 * 
	 */

	public static void main(String[] args) {

		
		TreeSet<String> set =new TreeSet<String>();
		
		
		//add
		set.add("A");
		set.add("G");
		set.add("B");
		set.add("T");
		System.out.println(set);
		System.out.println(set.last());//getting last element
		System.out.println(set.first());//getting first element
		
		TreeSet<String>tree1=new TreeSet<String>();
		tree1.addAll(set);
		
		System.out.println(tree1);
		
		
		//headset and tailset
		
		System.out.println(set.headSet("G"));//getting the less than mentioned element
		
		System.out.println(set.tailSet("B"));//getting greater and equal than mentioned element
		
		System.out.println(set.subSet("A", "G"));//getting inbetween element
		
		System.out.println(set.pollFirst());
		System.out.println("after poll first : "+set);
		
		//iterator
		
		
		TreeSet<Integer> in=new TreeSet<Integer>();
		
		Iterator<String> it=set.iterator();
		while (it.hasNext()) {
			System.out.println( it.next());
			
		}
		
		System.out.println(set.descendingSet());
		
		
		System.out.println("----------------------");
		//reverse iterator
		Iterator<String>in1=set.descendingIterator();
		while (in1.hasNext()) {
			System.out.println( in1.next());
			
		}
	}

}
