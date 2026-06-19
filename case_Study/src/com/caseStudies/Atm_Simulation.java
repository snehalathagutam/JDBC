package com.caseStudies;

import java.util.Scanner;

public class Atm_Simulation {

	static int pin = 3456;
	static long accNo = 484878839;
	static double balance = 1000;

	static void atmOperations1()
	{
		System.out.println("Select an Option ");
		System.out.println("1.Deposit");
		System.out.println("2.Withdraw");
		System.out.println("3.Check Balance");
		System.out.println("4.Mini Statement");
		System.out.println("5.Exit");

	}
	static void atmOperations() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Pin");

		if (pin == sc.nextInt()) {
			atmOperations1();
			
			switch (sc.nextInt()) {
			case 1 -> {
				System.out.println("Enter amount to deposit");
				double money = sc.nextDouble();
				balance = balance + money;
				System.out.println("Amount added Successfully: "+balance);
				atmOperations1();
			}
			case 2 -> {
				System.out.println("Enter amount to withdraw");
				double money = sc.nextDouble();
				if (money <= balance) {
					balance = balance - money;
					System.out.println("Collect your cash: " + money);
				} else {
					System.out.println("Insufficent funds!");
				}
				atmOperations1();
			}
			case 3 -> {
				System.out.println("Your Balance is: " + balance);
				atmOperations1();
			}
			case 4 -> {
				System.out.println("Account Number:" + accNo);
				System.out.println("Balance: " + balance);
				atmOperations1();
			}
			case 5->{
				System.exit(0);
			}
			}
		} else {
			System.out.println("Invalid Pin..");
		}
	}

	public static void main(String[] args) {
		System.out.println("Welcome to VCUBE Bank.....");
		atmOperations();
	}

}
