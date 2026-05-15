package com.javaconstructors;

public class Student1 {
	String name;
	int age;
	String course;
	
	Student1()
	{
		this("unknown",0,"unknown");
		System.out.println("Default constructor");
	}
	Student1(String name){
		this(name,0);
	}
	Student1(String name,int age)
	{
		this(name,age,"unknown");
	}
	Student1(String name,int age,String course)
	{
		this.name=name;
		this.age=age;
		this.course=course;
	}
	void show()
	{
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Course:"+course);
		System.out.println("=============");
	}
	public static void main(String[] args) 
	{
		Student1 s1=new Student1();
		s1.show();
		
		Student1 s2=new Student1("Lally",36);
		s2.show();
		
		Student1 s3=new Student1("Sneha",24,"JFS");
		s3.show();
		
	

	}

}
