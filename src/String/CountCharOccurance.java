package String;

import java.util.HashMap;
import java.util.Map;

public class CountCharOccurance {

	public static void main(String[] args) {

		String sh = "ILUVARCHANA";

		Map<Character, Integer> mapvalue = new HashMap<Character, Integer>();

		for (char ch : sh.toCharArray()) {

			mapvalue.put(ch, mapvalue.getOrDefault(ch, 0) + 1);

		}
		System.out.println(mapvalue);
		
		
		String s1="never give up rcb give up fuck up suck it up";
		
		Map<String, Integer> map1=new HashMap<String, Integer>();
		 String[] arr=s1.split(" ");
		
		for (String str : arr) {
			map1.put(str, map1.getOrDefault(str, 0)+1);
		}
		
		System.out.println(map1);
		
		
		
		String str1="Lol it ha";
		char[] ch = str1.replace(" ", "").toLowerCase().toCharArray();
		HashMap<Character, Integer> hash=new HashMap<Character, Integer>();
		
		for (char c : ch) {
			
			if (hash.get(c)==null) {
				hash.put(c, 1);
			} else {
				hash.put(c, hash.get(c)+1);
			}
			
			
		}
	
		System.out.println(hash);
		boolean duplicatefound=false;
		
		for (char c1 : hash.keySet()) {
			
			if (hash.get(c1)>1) {
				System.out.println("duplicate found : "+ c1);
				duplicatefound=true;
			}
		}
		
		if (!duplicatefound) {
			System.out.println("all the elements are unique");
		}
	}
	
	
	

}
