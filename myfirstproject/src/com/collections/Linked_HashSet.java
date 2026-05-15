package com.collections;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class Linked_HashSet {
	void meth1() 
	{
		LinkedHashSet<Object> lhs= new LinkedHashSet<Object>();
		
		lhs.add(100);//Insertion order is maintained
		lhs.add("Java");//heterogeneous data is allowed
		lhs.add(null);//null is allowed
		lhs.add(100);//duplicates are not allowed
		lhs.add(50);//available from java 1.4 version 
		lhs.add("Java");//default capacity is 16(Load factor is 0.75)s
		lhs.add(30);//size increases by double
		lhs.add(25);
		
		 Iterator<Object>i=lhs.iterator();
		 while(i.hasNext())
		 {
			 System.out.println(i.next());
		 }

	}

	public static void main(String[] args) {
		Linked_HashSet obj=new Linked_HashSet();
		obj.meth1();
	}

}
