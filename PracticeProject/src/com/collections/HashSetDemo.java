package com.collections;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo 
{
	public static void main(String[] args) {
		Set<Integer> set=new HashSet<>();
		set.add(56);
		set.add(43);
		set.add(94);
		set.add(4);
		set.add(116);
		set.add(82);
		
		for(Integer s:set)
		{
			System.out.println(s);
		}
		
	}

}
