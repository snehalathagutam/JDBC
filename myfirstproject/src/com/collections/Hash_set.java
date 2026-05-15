package com.collections;

import java.util.HashSet;
import java.util.Iterator;

public class Hash_set 
{
	void meth1()
	{
		HashSet<Object> hs=new HashSet<Object>();
		hs.add(100);//Insertion order is not maintained
		hs.add("Java");//heterogeneous data is allowed
		hs.add(null);//null is allowed
		hs.add(100);//duplicates are not allowed
		hs.add(50);//available from java 1.2 version 
		hs.add("Java");//default capacity is 16(Load factor is 0.75)s
		hs.add(30);//size increases by double
		hs.add(25);
		
		Iterator<Object> i=hs.iterator();
		
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
	}
	

	public static void main(String[] args) {
		Hash_set hs=new Hash_set();
		hs.meth1();

	}

}
