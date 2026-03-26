package com.labpractice;

public class CountOfObjects 
{
	static int count=0;
	
//	public CountOfObjects()
//	{
//		count++;
//		System.out.println("Constructor called...");
//	}
	
	{
		System.out.println("Instance executed...");
		count++;
	}

	public static void main(String[] args) 
	{
		CountOfObjects obj1=new CountOfObjects();
		CountOfObjects obj2=new CountOfObjects();
		CountOfObjects obj3=new CountOfObjects();
		CountOfObjects obj4=new CountOfObjects();
		
		
		
		System.out.println("Total Objects:"+count);
		
	}

}
