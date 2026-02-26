package Collections;

public class TreeMap {

	public static void main(String[] args) {

		java.util.TreeMap<String, Integer> tree=new java.util.TreeMap<String, Integer>();
		
		
		tree.put("King", 18);
		tree.put("Rohit", 45);
		tree.put("KL", 1);
		tree.put("Ashwin", 99);
		tree.put("Ganguly", 99);
		
		System.out.println(tree.entrySet());
		
		//null is not allowed
		//tree.put(null, 33);
		java.util.TreeMap tree1=new java.util.TreeMap();
		
		//ClassCastException: String cannot be compared to Integer
//		tree1.put("int", 1);
//		tree1.put(1, "tree1");
//		System.out.println(tree1.entrySet());
//		
	
	}

}
