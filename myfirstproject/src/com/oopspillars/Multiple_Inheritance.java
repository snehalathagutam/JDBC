package com.oopspillars;

interface In1{
	void method1();
	void method2();
	
//	default void meth()
//	{
//		System.out.println("Interface1 default method");
//	}
}

interface In2{
	void method2();
	void method3();
//	default void meth()
//	{
//		System.out.println("Interface1 default method");
//	}
}
interface In3 extends In2,In1{
	
}
class Test implements In3{

	@Override
	public void method1() {
		System.out.println("Method 1 ");
		
	}

	@Override
	public void method2() {
		System.out.println("Method 2");
		
	}

	@Override
	public void method3() {
		System.out.println("Method 3");
		
	}
	
}
public class Multiple_Inheritance {

	public static void main(String[] args) {
		In3 obj=new Test();
		obj.method1();
		obj.method2();
		obj.method3();

	}

}
