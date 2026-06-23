package com.opps;

class Student implements Cloneable{
	int id;
	String name;
	Address address;

	public Student(int id, String name, Address address) {
		this.id = id;
		this.name = name;
		this.address = address;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

}

class Address {
	String city = "Hyderabad";

}

public class ShallowCopy {
	public static void main(String[] args) throws CloneNotSupportedException {
		Address a = new Address();
		Student s1 = new Student(101, "Sneha", a);
		Student s2 = (Student)s1.clone();
		
		s1.id=109;
		s1.address.city="Banglore";
		s2.address.city="Ap";
		
		System.out.println("Student 1 ");
		System.out.println("Id:" + s1.id);
		System.out.println("name:" + s1.name);
		System.out.println("Address1:" + s1.address.city);
		System.out.println("=========");
		System.out.println("Student 2");
		System.out.println("Name:"+s2.name);
		System.out.println("Id:"+s2.id);
		System.out.println("Address:"+s2.address.city);

	}

}
