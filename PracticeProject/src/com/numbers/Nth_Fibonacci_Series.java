package com.numbers;

import java.util.Scanner;

public class Nth_Fibonacci_Series {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a range up to where");
		int r=sc.nextInt();
//		System.out.println("Enter a position");
//		int p=sc.nextInt();
		
		System.out.println();
		int n1=0;
		int n2=1;
		
		System.out.print(n1+" "+n2+" ");
		
		for(int i=0;i<=r-2;i++)
		{
			int n3=n1+n2;
			System.out.println(n3+" ");
			n1=n2;
			n2=n3;
			
			
		}
		
		
	}

}
