package com.copyconstructors;

public class Employee 
{
	int eid;
	double sal;
	
	Employee()
	{
		System.out.println("No Arg constructor...");
	}
	
	Employee(int eid,float sal)
	{
		this.eid=eid;
		this.sal=sal;
	}
	Employee(Employee e)
	{
		this.eid=e.eid;
		this.sal=e.sal;
	}
	void show()
	{
		System.out.println("Eid:"+eid);
		System.out.println("Salary:"+sal);
	}

	public static void main(String[] args) {
		Employee e1=new Employee(111,45000);
		e1.show();
		Employee e2=new Employee(e1);
		e2.sal=670000;
		e2.show();
	}

}
