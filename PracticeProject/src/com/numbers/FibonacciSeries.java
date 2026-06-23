package com.numbers;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {

		int n1=0;
		int n2=1;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number up to where you want to print: ");
		int n=sc.nextInt();
		System.out.print(n1+" "+n2);
		for(int i=1;i<=n-2;i++)
		{
			int n3=n1+n2;
			System.out.print(" "+n3);
			n1=n2;
			n2=n3;
		}
		
	}

}
