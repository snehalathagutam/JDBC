package com.oops.bankingproject;

import java.util.Scanner;

public class Loan 
{
	Scanner sc=new Scanner(System.in);
	 int getCustomerAge()
	 {
		 System.out.println("Enter age:");
		 int age=sc.nextInt();
		 return age;
	 }
	 double getCustomerSalary()
	 {
		 System.out.println("Enter salary:");
		 double sal=sc.nextDouble();
		 return sal;
	 }
	  int getCibilScore()
	 {
		 System.out.println("Enter your cibil score");
		 int cibil=sc.nextInt();
		 return cibil;
	 }
	boolean isValidAadhar()
	{
		System.out.println("Enter Aadhar Number..");
		String aadhar=sc.next();
		return aadhar.matches("\\d{12}");
	}
	
	boolean isValidPhone()
	{
		System.out.println("Enter your Mobile number");
		String phone=sc.next();
		return phone.matches("[6-9]\\d{9}");
	}
	//[A-Z]{5}[0-9]{4}[A-Z]{1}
	boolean isValidPan()
	{
		System.out.println("Enter your Pan");
		String pan=sc.next();
		return pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
	}
	String getCustomerAddress()
	{
		String address=null;
		System.out.println("Enter Flat no:");
		int flat=sc.nextInt();
		System.out.println("Enter Street name:");
		sc.nextLine();
		String street=sc.nextLine();
		System.out.println("Enter your city:");
		String city=sc.nextLine();
		System.out.println("Enter your state");
		String state=sc.nextLine(); 
		System.out.println("Enter your pin");
		long pin=sc.nextLong();
		
		address="Flat No:"+flat+", Street:"+street+", City:"+city+", State:"+state
				+", Pincode:"+pin;
		return address;
	}
	
	double getRateOfInterest()
	{
		return 10.5;
	}
	
	

}
