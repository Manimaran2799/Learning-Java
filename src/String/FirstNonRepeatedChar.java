package String;

import java.util.HashMap;

import java.util.Map;
import java.util.Scanner;

public class FirstNonRepeatedChar {

	public static void main(String[] args) {
		/*
		 * logic : check the each of char of string, if char count is more than 1 then
		 * we negotioted using hashmap and for loop
		 * 
		 */

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String str = sc.next().toLowerCase();

		// using hashmap we will store char and count of each char as key-value pair
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		// Logic for if every char of string are repeated
		boolean state = false;

		// using for loop
		for (int i = 0; i < str.length(); i++) {

			Character ch = str.charAt(i);
			if (map.get(ch) == null) {
				map.put(ch, 1);
			} else {

				map.put(ch, map.get(ch) + 1); // get the particular char key and increament the count value

			}

		}

		for (int i = 0; i < str.length(); i++) {
			Character ch = str.charAt(i);
			if (map.get(ch) == 1) {
				System.out.println("First non- repeated char in the given string : " + ch);
				state = true;
				break;

			}
		}
		if (!state) {
			System.out.println("all the characters in string are repeated ");
		}
	}

}
