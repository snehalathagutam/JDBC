package com.collections;
import java.util.ArrayList;
import java.util.Iterator;

public class Array_List {

	
	void meth1()
	{
		ArrayList<Object> al=new ArrayList<Object>();
		
		al.add(100);//Insertion order is maintained
		al.add(null);//null is allowed
		al.add("Bs");//duplicates are allowed
		al.add(200);//Heterogeneous data is allowed
		al.add(300);//available from 1.2 version 
		al.add(400);//default capacity 10
		al.add(500);//size increases by double
		al.add("Java");//not synchronized
		
		Iterator<Object> i=al.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
	}
	public static void main(String[] args) {
		Array_List al=new Array_List();
		al.meth1();
	}

}
