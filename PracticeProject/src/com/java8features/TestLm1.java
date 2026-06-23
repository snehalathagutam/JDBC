package com.java8features;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


interface In1{
	int add(int a,int b,int c);
}
public class TestLm1 {

	public static void main(String[] args) {
		
		In1 i=(a,b,c)->{
			return a+b+c;
		};
		System.out.println(i.add(1, 1, 1));
		
		List<Integer> li= Arrays.asList(8,2,6,1,0,3,2,8,2,9);
		
		Comparator<Integer> c=(o1,o2)->(o1<o2)?-1:(o1>o2)?1:0;
		
		Collections.sort(li,c);
		
		System.out.println(li);
			
		
		

	}

}
