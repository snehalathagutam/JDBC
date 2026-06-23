package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Test {

	public static void main(String[] args) {
		
		Map<Integer,String> map=new HashMap<>();
		map.put(1,"Sneha");
		map.put(2,"Sriram");
		map.put(3,"Laxmi");
		map.put(4,"Abhiram");
		
		Set<Entry<Integer,String>> set=map.entrySet();
		
		for(Entry<Integer,String> entry:set) {
			System.out.println(entry.getKey()+"  "+entry.getValue());
		}

	}

}
