package com.labpractice;

public class CallingTwoMetods {
	
	
	void method1()
	{
		System.out.println("Instance method1 executed");
		method2();
	}
	void method2() {
		System.out.println("Instance method2 executed");
		method3();
	}
	static void method3()
	{
		System.out.println("Static method3 executed");
		method4();
	}
	static void method4()
	{
		System.out.println("Static  method4 executed");
	}
     
	static{
		System.out.println("Calling 2 methods from Static block");
		CallingTwoMetods obj=new CallingTwoMetods();
		obj.method1();
		
	}
	public static void main(String[] args) {
		
        
	}

}
