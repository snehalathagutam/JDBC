package com.javaconstructors;

class Employeee {

	int id;
	String name;
	Department dept;

	public Employeee(int id, String name, Department dept) {
		this.id = id;
		this.name = name;
		this.dept = dept;
	}

	public Employeee(Employeee e) {
		this.id = e.id;
		this.name = e.name;
		this.dept = new Department(e.dept);
	}

}

class Department {

	String dept;

	public Department(String dept) {
		this.dept = dept;
	}
	public Department(Department dept)
	{
		this.dept=dept.dept;
	}
}

public class DeepCopy {

	public static void main(String[] args) {
		Department d = new Department("It");
		Employeee e1 = new Employeee(101, "Latha", d);
		Employeee e2 = new Employeee(e1);
		e2.id=102;
		e2.dept.dept="hr";
		System.out.println("emp1....");
		System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(e1.dept.dept);
		System.out.println("================");
		System.out.println("emp2....");
		System.out.println(e2.id);
		System.out.println(e2.name);
		System.out.println(e2.dept.dept);

	}

}
