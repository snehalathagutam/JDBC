package com.javaintro;

public class Customer {
	
	 void method1() {
		System.out.println("Method called");
		Customer c2=new Customer();
	}
	 protected void finalize()
	 {
		 System.out.println("Finalize called");
	 }

	public static void main(String[] args) {
		Customer c1=new Customer();
		c1.method1();
		System.gc();

	}

}
