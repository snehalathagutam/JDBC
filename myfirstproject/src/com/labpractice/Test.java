package com.labpractice;

public class Test {

	static int  a=10;
	int b=20;
	
	void meth1()
	{
		a++;
		b++;
	}
	
	public static void main(String[] args) 
	{
		
		
		Test t1=new Test();
		Test t2=new Test();
		
		t1.meth1();
		t2.meth1();
		
		System.out.println(t1.a+" "+t1.b);
		System.out.println(t2.a+" "+t2.b);
		
	}
		
	
}
