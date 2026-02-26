package Collections;

import java.util.HashMap;

public class LinkedHashMap {

	public static void main(String[] args) {

		//LinkedHashMap
		
		java.util.LinkedHashMap<String, String> lm=new java.util.LinkedHashMap<String, String>();
		
		lm.put("Suriya ", "Jyothika");
		lm.put("Aarya", "Sayeesha");
		lm.put("Fafa", "Nazriya");
		lm.put(null, "Tour");
		lm.put(null, "roar");
		
		System.out.println(lm.entrySet());
		
		//HashMap
		
		HashMap<String, String> lm1=new HashMap<String, String>();
		lm1.put("Suriya ", "Jyothika");
		lm1.put("Aarya", "Sayeesha");
		lm1.put("Fafa", "Nazriya");
		
		System.out.println(lm1.entrySet());
		
	}

}
