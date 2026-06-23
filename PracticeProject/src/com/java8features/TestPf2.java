package com.java8features;

import java.util.function.Predicate;

public class TestPf2 {

	public static void main(String[] args) {
		String[] names= {"abacd","Hello","Sneha","pqr"};
		Predicate<String> p1=(s)->s.contains("s");
		Predicate<String> p2=(s)->s.contains("n");
		Predicate<String> p3=(s)->s.contains("l");
		
		for(String name:names) {
			if(p1.or(p2).or(p3).negate().test(name))
			{
				System.out.println(name);
			}
		}
		
		
		
		

	}

}
