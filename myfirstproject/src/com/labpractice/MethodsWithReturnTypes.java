package com.labpractice;

public class MethodsWithReturnTypes 
{
	static byte method1()
	{
		return 10;
	}
	
	static short method2()
	{
		return 20;
	}
	static int method3()
	{
		return 30;
	}
	
	static long method4()
	{
		return 40;
	}
	
	 void show()
	{
		System.out.println("Byte method returned:"+MethodsWithReturnTypes .method1());
		System.out.println("short method returned:"+MethodsWithReturnTypes .method2());
		System.out.println("int method returned:"+MethodsWithReturnTypes .method3());
		System.out.println("long method returned:"+MethodsWithReturnTypes .method4());
	}
	
	

	public static void main(String[] args)
	{
		
         new MethodsWithReturnTypes().show();
	}

}
