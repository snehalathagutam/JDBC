package com.oopspillars;

import java.util.Scanner;

public class BankAccount {
	private long accountNumber;
	private double balance;
	private int option;

	Scanner sc = new Scanner(System.in);


	BankAccount(long accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	void options() {
		do {
			System.out.println("=============================");
			System.out.println("Select option from below");
			System.out.println("1.Withdraw");
			System.out.println("2.Deposit");
			System.out.println("3.Check Balance");
			System.out.println("4.Account Details");
			System.out.println("5.Exit");
			option = sc.nextInt();

			switch (option) {
			case 1:
				System.out.println("Enter amount to withdraw");
				double amount = sc.nextDouble();
				if (amount <= 0) {
					System.out.println("Enter a valid amount...");
				}
					else  if (amount > balance) {
					System.out.println("Insufficient funds..!");
				} 
				 else {
					balance = balance - amount;
					System.out.println("Please collect your cash..");
				}
				break;

			case 2:
				System.out.println("Enter amount to Deposit..");
				double amt = sc.nextDouble();
				if (amt > 0) {
					balance = balance + amt;
					System.out.println("Amount Deposited Successfully..");
				}
				else {
					System.out.println("Cannot deposit the amount you entered...Please Check....!");
				}
				break;
			case 3:
				System.out.println("Balance:" + balance);
				break;
			case 4:
				System.out.println("Account Number:" + accountNumber);

			}
		} while (option !=5);
	}

	public double getBalance() {
		return balance;
	}

}
