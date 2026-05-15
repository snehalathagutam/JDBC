package com.javaconstructors;

public class Student 
{
	int sid;
	String sname;
	
	{
		System.out.println("Instace executed...");
	}
	Student()
	{
		
		System.out.println("No arg constructor executed...");
		this(101,"Snehalatha");
		
	}
	Student(int sid,String sname)
	{
		this.sid=sid;
		this.sname=sname;
		System.out.println("Parameterized constructor...");
	}
	
	public static void main(String[] args) {
		Student s1=new Student();

	}

}
