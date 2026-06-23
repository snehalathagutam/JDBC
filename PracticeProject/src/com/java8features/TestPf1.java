package com.java8features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TestPf1 {

	public static void main(String[] args) {
	Predicate<Integer> p=(i)->i%2==0;
	System.out.println(p.test(12));
	
	Predicate<String> p1=(s)->s.toUpperCase().contains("S");
	System.out.println(p1.test("snehaLatha"));
	
	Function<Integer,Integer> f1=(i)->i*i;
	
	System.out.println(f1.apply(2));
	
	Function<String,String> f2=(s)->s.concat("Hi");
	System.out.println(f2.apply("Hello   "));
	
	Consumer<String> c1=(s)->{
		System.out.println(s.length());
	};
	c1.accept("Hi");
	
	Supplier<String> s=()->{
		String s1="Gm";
		return s1;
	};
	System.out.println(s.get());

	}

}
