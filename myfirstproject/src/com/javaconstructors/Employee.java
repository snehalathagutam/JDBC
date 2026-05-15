package com.javaconstructors;

public class Employee
{
	int eid;
	String ename;
	String designation;
	double sal;
	
	Employee()
	{
		
		System.out.println("No arg constructor executed...");
	}
	
	Employee(int eid,String ename)
	{
		System.out.println("2-Arg constructor executed...");
	}
	
	Employee(int eid,String ename,String designation)
	{
		System.out.println("3-arg constructor constructor executed...");
	}
	
	Employee(int eid,String ename,String designation,double sal )
	{
		this.eid=eid;
		this.ename=ename;
		this.designation=designation;
		this.sal=sal;
		System.out.println("4-Arg constructor executed...");
	}
	
	public static void main(String[] args) {
		Employee e1=new Employee();
		Employee e2=new Employee(101,"Latha");
		System.out.println(e2.eid);
		System.out.println(e2.ename);
	}

}
