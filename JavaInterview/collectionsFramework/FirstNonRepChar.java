package collectionsFramework;

import java.util.*;

public class FirstNonRepChar {
	public static void main(String[] args) {
		String str = "swiss";
		char[] chars = str.toLowerCase().toCharArray();

		Map<Character, Integer> map = new LinkedHashMap<>();

		for (char c : chars) {
			map.put(c, map.getOrDefault(c, 0) + 1);

		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			if(entry.getValue() == 1) {
				System.out.println("First non-repeated char: "+ entry.getKey());
				return;
			}
		}
	}

}