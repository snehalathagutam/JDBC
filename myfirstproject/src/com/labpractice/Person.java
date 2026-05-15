package com.labpractice;

public class Person 
{
	String name;
	int age;
	
	public Person(int age,String name)
	{
		this.age=age;
		this.name=name;
	
	}
	
	public static void main(String[] args) 
	{
		Person p=new Person(101,"Java");
		System.out.println("Name:"+p.name);
		System.out.println("Name:"+p.age);

	}

}
