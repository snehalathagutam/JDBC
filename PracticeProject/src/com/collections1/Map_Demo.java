package com.collections1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Map_Demo {

	public static void main(String[] args) {
		Map<Integer,String> m=new HashMap<>();
		m.put(1,"Ap");
		m.put(2, "Ts");
		m.put(3, "Bg");
		
		m.put(4,"tn");
		m.put(5, "sr");
		m.put(6, "Hy");
		
		Set<Map.Entry<Integer,String>> s=new HashSet<>(m.entrySet());
		
		for(Map.Entry<Integer, String> entry:s)
		{
			System.out.println(entry.getKey()+"   "+entry.getValue());
		}
		
		

	}

}
