package com.numbers;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a Number");
		int n=sc.nextInt();
		
		int temp=n;
		int rev=0;
		
		while(n>0)
		{
			int rem=n%10;
			rev=rev+rem*10;
			n=n/10;
		}
		if(rev==temp)
			System.out.println("Palindrome");
		else
			System.out.println("Not Palindrome");
		
		
	}
}
