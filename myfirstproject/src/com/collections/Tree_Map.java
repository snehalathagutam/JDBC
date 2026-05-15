package com.collections;

import java.util.Iterator;
import java.util.TreeSet;

public class Tree_Map {
	void meth1() 
	{
		TreeSet<Object> ts= new TreeSet<Object>();
		
		ts.add(100);//Insertion order is  not maintained but sorting order is maintained
		ts.add("Java");//heterogeneous data is not allowed==> classcast exception raises
		ts.add(null);//null is not allowed-> NullPointerException
		ts.add(100);//duplicates are not allowed
		ts.add(50);//available from java 1.2version 
		ts.add("Java");//default capacity is 16(Load factor is 0.75)s
		ts.add(30);//size increases by double
		ts.add(25);
		
		 Iterator<Object>i=ts.iterator();
		 while(i.hasNext())
		 {
			 System.out.println(i.next());
		 }

	}

	public static void main(String[] args) {
		

	}

}
