package com.javaconstructors;

// Performing constructor chaining
public class Customer {
	int cid;
	String cname;
	
	{
		System.out.println("Instance block is executed");

	}

	Customer() {
		System.out.println("No Arg Constructor executed");

	}

	Customer(int cid, String cname) {

		
		System.out.println("Parameterized constructor");
		
//		this.cid = cidM1();
//		this.cname = cnamem2();
		this();

	}

	private String cnamem2() {
		// TODO Auto-generated method stub
		System.out.println("Hello javavvvvvvv");
		return "jfs";
	}

	private int cidM1() {
		System.out.println("Hello pythi");
		return 10;
	}

	public static void main(String[] args) {
		Customer c = new Customer(101, "Sneha");
		// Customer c1=new Customer();
//		System.out.println("cid:" + c.cid);
//		System.out.println("cid:" + c.cname);
	}

}
