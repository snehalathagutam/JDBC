package com.copyconstructors;

public class StudentCopy 
{
	int sid;
	String sname;
	int marks;
	
	StudentCopy()
	{
		this(0,0);
	}
	
	StudentCopy(int sid,int marks)
	{
		this("unknown",0);
	}
	
	StudentCopy(String name,int marks)
	{
		this(0,"unknown",0);
	}
	StudentCopy(int sid,String sname,int marks)
	{
		this.sid=sid;
		this.sname=sname;
		this.marks=marks;
		
	}
	
	void show()
	{
		System.out.println("Sid:"+sid);
		System.out.println("Sname:"+sname);
		System.out.println("Marks:"+marks);
	}
	public static void main(String[] args) {
		StudentCopy s1=new StudentCopy(101,56);
		s1.show();
	}
	
}
