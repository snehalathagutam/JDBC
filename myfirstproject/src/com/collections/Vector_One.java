package com.collections;

import java.util.Iterator;
import java.util.Vector;

public class Vector_One {
void meth1()
{
	Vector<Object> v=new Vector<Object>();
	v.add(100);//Insertion order is maintained
	v.add("Java");//heterogeneous data is allowed
	v.add(null);//null is allowed
	v.add(100);//duplicates are allowed
	v.add(50);//available from java 1.0 version it is a Legacy class
	v.add("Java");//default capacity is 10
	v.add(30);//size increases by double
	v.add(25);//Synchronized
	
	Iterator<Object> i=v.iterator();
	while(i.hasNext())
	{
		System.out.println(i.next());
	}
	
	
}
	public static void main(String[] args) {
		Vector_One v=new Vector_One();
		v.meth1();
	}

}
