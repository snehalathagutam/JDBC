package com.javaconstructors;

class Studentt  implements Cloneable{

	int id;
	String name;
	Address address;

	public Studentt(int id, String name, Address address) {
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

	String name;

	public Address(String name) {
		this.name = name;

	}
}

public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException{
		
		Address add=new Address("Hyderabad");
		Studentt s1=new Studentt(101,"Sneha",add);
		
		Studentt s2=(Studentt)s1.clone();
		s2.id=102;
		s2.address.name="Banglore";
		System.out.println("Std-1...");
		System.out.println("id:"+s1.id);
		System.out.println("Name:"+s1.name);
		System.out.println("Address:"+s1.address.name);
		System.out.println("===================");
		System.out.println("Std-2...");
		System.out.println("id:"+s2.id);
		System.out.println("Name:"+s2.name);
		System.out.println("Address:"+s2.address.name);
		
		
		
		

	}

}
