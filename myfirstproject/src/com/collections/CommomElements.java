package com.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CommomElements {

	public static void main(String[] args) {
		
		Set<Integer> s1=new LinkedHashSet<>();
		s1.add(10);
		s1.add(20);
		s1.add(30);
		s1.add(40);
		System.out.println("Set 1:"+s1);
		List<Integer> l1=new ArrayList<>(s1);
		
		Set<Integer> s2=new HashSet<>();
		s2.add(100);
		s2.add(20);
		s2.add(200);
		s2.add(300);
		System.out.println("Set 2:"+s2);
		List<Integer> l2=new ArrayList<>(s2);
		
		for(int i=0;i<l1.size();i++)
		{
			for(int j=0;j<l2.size();j++)
			{
				if(l1.get(i)==(l2.get(j)))
				{
					System.out.println("Common elements:"+l1.get(i));
				}
			}
		}
		
		
		System.out.println("==================================");
		
		//System.out.println("Common data: "+s1.retainAll(s2));
	}

}
