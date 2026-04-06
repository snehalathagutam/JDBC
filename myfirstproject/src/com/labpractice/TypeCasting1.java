package com.labpractice;

public class TypeCasting1 {
	double num=94.888;
	int a=(int)num;
	float f=(float)num;
	long l=(long)num;
	
	public static void main(String[] args) 
	{
		TypeCasting1 obj=new TypeCasting1();
		System.out.println("Double:"+obj.num);
		System.out.println("Int:"+obj.a);
		System.out.println("Float:"+obj.f);
		System.out.println("Long:"+obj.l);
		
	}

}
