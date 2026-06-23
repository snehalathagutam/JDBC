package com.oops1;

public class ProductDriver {

	public static void main(String[] args) {

		Product p = new Product();
		p.setName("Mac");
		p.setPrice(150000.00);
		System.out.println("Product name:" + p.getName());
		System.out.println("Product Price:" + p.getPrice());
	}

}
