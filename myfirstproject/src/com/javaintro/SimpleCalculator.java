package com.javaintro;

import java.util.Scanner;

public class SimpleCalculator {
	static Scanner sc=new Scanner(System.in);
	
	int add(int num1,int num2)
	{
		return num1+num2;
	}
	int sub(int num1,int num2)
	{
		return num1-num2;
	}
	int mul(int num1,int num2)
	{
		return num1*num2;
	}
	double div(int num1,int num2)
	{
		return num1/num2;
	}
	double mod(int num1,int num2)
	{
		return num1%num2;
	}
	public static void main(String[] args) {
		System.out.println("Casio..... cals");
		System.out.println("Enter first number");
		int num1=sc.nextInt();
		System.out.println("Enter second number");
		int num2=sc.nextInt();
		
		SimpleCalculator cal=new SimpleCalculator();
		
		System.out.println("Addition: "+cal.add(num1, num2));
		System.out.println("Substraction: "+cal.sub(num1, num2));System.out.println("Addition: "+cal.add(num1, num2));
		System.out.println("Mutiplication: "+cal.mul(num1, num2));
		System.out.println("Division: "+cal.div(num1, num2));
		System.out.println("Modulus: "+cal.mod(num1, num2));
	}

}
