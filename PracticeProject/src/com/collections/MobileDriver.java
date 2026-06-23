package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MobileDriver {

	public static void main(String[] args) {
		List<Mobile> list = new ArrayList<>();
		Mobile m1 = new Mobile("One+", "Black", 20000.00);
		Mobile m2 = new Mobile("Iphone", "Pink", 50000.00);
		Mobile m3 = new Mobile("Samsung", "White", 10000.00);
		Mobile m4 = new Mobile("Redmi", "Grey", 30000.00);
		list.add(m1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		
		Collections.sort(list);
        for(Mobile l:list)
        {
        	System.out.println(l);
        }
	}

}
