package com.javaconstructors;

public class Account {

	long accountNumber;
	double balance;
	
	Account(long accountNumber)
	{
		this(accountNumber,660000);
	}
	Account(long accountNumber,double balance)
	{
		this.accountNumber=accountNumber;
		this.balance=balance;
	}
	
	void show()
	{
		System.out.println("Account Number:"+accountNumber);
		System.out.println("Balance:"+balance);
	}
	
	public static void main(String[] args) {
		Account a1=new Account(23578936783l);
		a1.show();
		Account a2=new Account(63676328783l,5000000);
		a2.show();

	}

}
