package Arrays;


import java.util.HashMap;
import java.util.Map;

public class Finding_Missing_multiple_Characters {

	public static void main(String[] args) {

		char[] arr = { 'A', 'B', 'D', 'F', 'H' };
		Map<Character, Integer> map=new HashMap<Character, Integer>();
		
		for (char ch : arr) {
			if (map.get(ch)==null) {
				map.put(ch, 1);
			}
				
			}
		for (char i = 'A'; i < 'H'; i++) {
			
			if (!map.containsKey(i)) {
				System.out.println(i);
			}
		
		}
		}

	}


