package com.oopspillars;

public class UseBankAccount {

	public static void main(String[] args) {
		BankAccount b1=new BankAccount(54656536526l,500);
		b1.options();
		System.out.println(b1.getBalance());
	}

}
