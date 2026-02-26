package Day_20_Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * methods: add(),add(index,"values"),remove(), removeall(),clear(),get(),set(index,"values"),size()
 * iterator:  we use inbuild interator method--->hasnext(), next()
 * 
 * 
 */

public class ArrayList_Demo {

	public static void main(String[] args) {
	
		
   //Declaration		
	ArrayList myList=new ArrayList();
	//List myList=new ArrayList(); // child storing in parent
	
	//if we need to access only homogeneous
	//ArrayList<Integer> myList=new ArrayList<Integer>();
	
	
	//adding the items or objects on arraylist-->add method
	myList.add("Manimaran");
	myList.add(23);
	myList.add(null);
	myList.add(true);
	myList.add("Manimaran");
	myList.add(23.00);
	
	
	//Printing 
	System.out.println(myList);
	
	//know the size of the ArrayList
	System.out.println("Size of the Index : "+myList.size());
	
	//insert of items or elements in between
	myList.add(2, "Triple H");
	

	System.out.println("After inserting an element : "+myList);
	
	//Removing the element
	myList.remove(6);
	System.out.println("After deleting 5th index : "+ myList);
	
	//updation or modify
	myList.set(0, "Maaran ");
	
	System.out.println("After made an updation :" + myList);
	
	//if we need to get particular element or item or object
	
	System.out.println(myList.get(2));
//	
//	//how to read the List
//	for(int i=0;i<myList.size();i++) {
//		System.out.println(myList.get(i));
//	}
//	
//	for (Object x : myList) {
//		System.out.println(x);
//	}
//		
	
	//by using Iterator
	Iterator it = myList.iterator();
	System.out.println(it.next());
	
	while(it.hasNext()) {
		System.out.println(it.next());
	}
	
	//for removing random elements
	ArrayList myList2=new ArrayList();
	myList2.add("Manimaran");
	myList2.add("Triple H");
	
	myList.removeAll(myList2);
	
	System.out.println("after Removing : "+myList);
	
	//remove entire data's from list
	myList.clear();
	System.out.println("All items from MyList has been cleared "+myList);
	
	}

}
