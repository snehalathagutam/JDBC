package com.javaconstructors;

public class Employee1 
{
	int id;
	String name;
	double sal;
	
	Employee1()
	{
		this(0,"unknown",0.0);
	}
	
	Employee1(int id)
	{
		this(id,"unknown",0.0);
	}
	Employee1(String name)
	{
		this(0,name,0.0);
	}
	Employee1(double sal)
	{
		this(0,"unknown",sal);
	}
	Employee1(int id,String name,double sal)
	{
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	void show()
	{
		System.out.println("Emp id:"+id);
		System.out.println("Emp name:"+name);
		System.out.println("Emp sal:"+sal);
		System.out.println("=====================");
	}

	public static void main(String[] args) {
		Employee1 e1=new Employee1(101);
		e1.show();
		Employee1 e2=new Employee1("Latha");
		e2.show();
		Employee1 e3=new Employee1(90000.0);
		e3.show();
		Employee1 e4=new Employee1(104,"Gsl",1000000.0);
		e4.show();
		
		
		
	}

}
