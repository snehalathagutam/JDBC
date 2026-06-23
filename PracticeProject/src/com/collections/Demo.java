package com.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Demo {
	int a=10;
	
	{
		a=a+10;
		System.out.println("Instance :"+a);
	}
	void meth1() {
		System.out.println("Meth"+a);
	}
	public static void main(String[] args) {
		
		Demo d=new Demo();
		Demo d1=new Demo();
		d.meth1();
		d1.meth1();
		System.out.println("Main:"+d.a);
		
	
	}

}
