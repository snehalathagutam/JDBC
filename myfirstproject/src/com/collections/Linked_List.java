package com.collections;

import java.util.Iterator;
import java.util.LinkedList;

public class Linked_List {

	void meth1() {
		LinkedList<Object> li = new LinkedList<Object>();
		li.add(10);// Insertion order is maintained
		li.add(null);// heterogeneous data is allowed
		li.add("Java");// null is allowed
		li.add(10);// duplicates are allowed
		li.add("Java");// available from java 1.2 version
		li.add("bs");// default capacity is 0
		li.add(6);// size increases by double
		li.add(20);// Not synchronized

//		System.out.println(li);

		Iterator<Object> i = li.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}

	}

	public static void main(String[] args) {
		Linked_List li = new Linked_List();

		li.meth1();
	}

}
