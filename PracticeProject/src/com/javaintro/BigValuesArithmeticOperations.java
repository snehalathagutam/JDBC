package com.javaintro;

import java.math.BigInteger;

public class BigValuesArithmeticOperations {
	static BigInteger b1 = new BigInteger("2");
	static BigInteger b2 = new BigInteger("2");

	public static void main(String[] args) {

		System.out.println(b1.add(b2));
		System.out.println(b1.subtract(b2));
		System.out.println(b1.multiply(b2));
		System.out.println(b1.divide(b2));
		System.out.println(b1.remainder(b2));
	
		//4,0,4,1,0
	}
	

}
