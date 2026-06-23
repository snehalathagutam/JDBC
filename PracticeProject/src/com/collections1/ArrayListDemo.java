package com.collections1;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<>();
		li.add(10);
		li.add(30);
		li.add(24);
		li.add(2);
		li.add(54);
		
		System.out.println(li);
		for(Integer l:li) {
			System.out.print(l+" ");
		}
		
		System.out.println("Collection Methods:");
		List<Integer> l1=new ArrayList<>();
		
		System.out.println(l1.addAll(li));
		
		System.out.println(l1.contains(10));
		System.out.println(l1.containsAll(li));
		
		//li.clear();
		System.out.println(li);
		
		List<Integer> sublist=li.subList(0, 3);
		System.out.println(sublist);
		
		
	}
}
