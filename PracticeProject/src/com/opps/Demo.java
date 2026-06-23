package com.opps;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		
		List<Integer> list=new ArrayList<>();
		list.add(100);
		list.add(200);
		list.add(300);
//		
//		for(Integer li:list)
//		{
//			list.add(30);
//		}
		
		Iterator<Integer>i=list.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
			i.remove();
		}

	}

}
