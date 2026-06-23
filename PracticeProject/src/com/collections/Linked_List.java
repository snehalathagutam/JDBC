package com.collections;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Linked_List {

	public static void main(String[] args) {
		List<Object> list = new LinkedList<>();
		list.add(100);
		list.add(null);
		list.add("Anime");
		list.add(600);
		list.add('C');
		list.add(null);

		for (Object l : list) {
			System.out.println(l);
		}
		System.out.println("======================");
		ListIterator li = list.listIterator();
		while (li.hasNext()) {
			System.out.println(li.next());
		}
		System.out.println("======================");
		while (li.hasPrevious()) {
			System.out.println(li.previous());
		}
	}

}
