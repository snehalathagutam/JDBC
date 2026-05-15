package com.copyconstructors;

public class Student 
{
	int sid;
	String sname;
	
	Student(){
		System.out.println("default constructor is executed...");
	}
	
	Student(int sid)
	{
		this.sid=sid;
	}
	
	Student(Student s,String sname)
	{
		this.sid=s.sid;
		this.sname=sname;
	}
	
	void show()
	{
		System.out.println("Student id:"+sid);
		System.out.println("Student name:"+sname);
		
	}
	public static void main(String[] args) {
		Student s1=new Student(101);
		s1.show();
		
		Student s2=new Student(s1,"Sneha");
		s2.show();
		
	}

}
