package com.labpractice;

import java.util.Scanner;

public class PrintingReturnValues
{
	static byte method1(byte b)
	{
		return b;
	}
	static short method2(short s)
	{
		return s;
	}
	
	static int method3(int a)
	{
		return a;
	}
	static long method4(long l)
	{
		return l;
	}
	static float method5(float f)
	{
		return f;
	}
	static double method6(double d)
	{
		return d;
	}
	static char method7(char c)
	{
		return c;
	}
	static boolean method8(boolean b)
	{
		return b;
	}
	static void show()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome to Show method");
		System.out.println("Enter a byte value");
		byte b=sc.nextByte();
		System.out.println("your byte value is:"+method1(b));
		
		System.out.println("Enter a short value");
		short s=sc.nextShort();
		System.out.println("your short value is:"+method2(s));
		
		System.out.println("Enter a int value:");
		int a=sc.nextInt();
		System.out.println("Int value:"+method3(a));
		
		System.out.println("Enter long:");
		long l=sc.nextLong();
		System.out.println("Lonv value:"+method4(l));
		
		System.err.println("Enter float:");
		float f=sc.nextFloat();
		System.out.println("Float value:"+method5(f));
		
		System.out.println("Enter double value:");
		double d=sc.nextDouble();
		System.out.println("Double value:"+method6(d));
		
//		System.out.println("Enter a char value");
//		char c=sc.next();
//		
		
		System.out.println("Enter true or false");
		boolean v=sc.nextBoolean();
		System.out.println("Boolean value:"+method8(v));
		
	}

	public static void main(String[] args) {
		show();
	}

}
