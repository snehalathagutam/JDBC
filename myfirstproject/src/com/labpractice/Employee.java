package com.labpractice;

public class Employee 
{
	int id;
	String name;
	String email;
	double sal;
	
	static String companyName="Software Solutions";

	public static void main(String[] args) 
	{
		Employee e1=new Employee();
		e1.id=101;
		e1.name="Sneha";
		e1.email="sneha@gmail.com";
		e1.sal=45000;
		
		Employee e2=new Employee();
		e2.id=102;
		e2.name="Latha";
		e2.email="latha@gmail.com";
		e2.sal=50000;
		
		Employee e3=new Employee();
		e3.id=103;
		e3.name="Chinni";
		e3.email="chinni@gmail.com";
		e3.sal=60000;
				
		System.out.println("====Software Solutions Employees Details===");
		System.out.println("Emp Id:"+e1.id);
		System.out.println("Name:"+e1.name);
		System.out.println("Email:"+e1.email);
		System.out.println("Salary:"+e1.sal);
		System.out.println("Company Name:"+companyName);
		
		System.out.println("---------------------------");
		System.out.println("Emp Id:"+e2.id);
		System.out.println("Name:"+e2.name);
		System.out.println("Email:"+e2.email);
		System.out.println("Salary:"+e2.sal);
		System.out.println("Company Name:"+companyName);
		
		System.out.println("---------------------------");
		System.out.println("Emp Id:"+e3.id);
		System.out.println("Name:"+e3.name);
		System.out.println("Email:"+e3.email);
		System.out.println("Salary:"+e3.sal);
		System.out.println("Company Name:"+companyName);
		System.out.println("---------------------------");
		
		
		
		
		

	}

}
