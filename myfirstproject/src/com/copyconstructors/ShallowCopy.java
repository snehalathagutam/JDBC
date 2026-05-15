package com.copyconstructors;

class Student1 implements Cloneable {
	int id;
	String name;
	Address1 address;

	public Student1(int id, String name, Address1 a1) {
		super();
		this.id = id;
		this.name = name;
		this.address = a1;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

}

class Address1 {
	String city;

	public Address1(String city) {
		super();
		this.city = city;
	}

}

public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("Main method Started...");
		Address1 a1 = new Address1("Hyd");

		Student1 s1 = new Student1(101, "Sneha", a1);
		System.out.println("Student 1...");
		System.out.println("id:" + s1.id);
		System.out.println("Name:" + s1.name);
		System.out.println("Addredd:" + s1.address.city);

		Student1 s2 = (Student1) s1.clone();

//		Student1 s2=new Student1(s1);

		s2.address.city = "Banglore";
		s2.id = 102;
		System.out.println("===========");
		System.out.println("Student 2...");
		System.out.println("id:" + s2.id);
		System.out.println("Name:" + s2.name);
		System.out.println("s1.City" + s1.address.city);
		System.out.println("Addredd:" + s2.address.city);

	}

}
