package com.labpractice;

public class Bank {
	static int accountNumber=100;
	String name;
	int balance;
	
	void printData()
	{
		System.out.println("Account Number:"+accountNumber);
		System.out.println("Name:"+name);
		System.out.println("Balance:"+balance);
	}
	
	{
		accountNumber++;
	}
	public static void main(String[] args) {
		Bank b1=new Bank();
		b1.accountNumber=100;
		b1.name="Navya";
		b1.balance=10000;
		b1.printData();
		
		Bank b2=new Bank();
		b2.name="Sneha";
		b2.balance=5000;
		b2.printData();
	}
}
