package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Student {

	public static void main(String[] args) {

		List<Object> list = new ArrayList<>();
		list.add(100);
		list.add("Anime");
		list.add(600);
		list.add('C');
		list.add(null);
		list.add(null);
		for (Object l : list) {
			System.out.println(l);
		}
		
		List<String> list1 =new ArrayList<>();
		
		list1.add("Sneha");
		list1.add("Latha");
		list1.add("Jfs");
	
		
		System.out.println(list1);
		List<Object> list2=new ArrayList<>();
		list2.addAll(list);
		list2.addAll(list1);
		System.out.println(list2);


	}
}