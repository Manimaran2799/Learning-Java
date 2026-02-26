package Collections;

import java.util.HashSet;

public class HashMap {

	public static void main(String[] args) {

		// HashMap

		java.util.HashMap<String, String> HM = new java.util.HashMap<String, String>();

		// put method for adding the entries
		HM.put(null, "KIll");
		HM.put("REG222", null);
		HM.put("REG100", "Dani Daniels");// ENTRY-(Key Values)
		HM.put("REG101", "Jenifer");
		HM.put("REG101", "KEn");
		HM.put("REG102", "Kaanchana");
		HM.put("REG10", "King");
		HM.put("REG11", "Munima");

		System.out.println(HM.get("REG101"));

		// adding into another hashmap
		java.util.HashMap<String, String> hm1 = new java.util.HashMap<String, String>();
		hm1.putAll(HM);
		System.out.println(hm1.get("REG101"));

		// clone
		System.out.println("Cloned : " + HM.clone());

		// for getting only keys
		System.out.println(hm1.keySet());

		// getting only values
		System.out.println(HM.values());

		// checking the map isempty
		System.out.println(HM.isEmpty());

		// entryset--->get all the entries
		System.out.println(HM.entrySet());

	}

}
