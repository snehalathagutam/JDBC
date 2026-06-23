package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class FrequencyOfCharacters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc.nextLine();
		char[] chr = str.toCharArray();

		Map<Character, Integer> map = new HashMap<>();

		for (char c : chr) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}
		
		Set<Entry<Character,Integer>>entry=map.entrySet();
		
		for(Entry<Character,Integer> e:entry)
		{
			System.out.println(e.getKey()+"-"+e.getValue());
		}
	}

}
