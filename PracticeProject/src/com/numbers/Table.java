package com.numbers;

import java.util.Scanner;
//2*1=2
public class Table {

	static void mulTable(int number,int range )
	{
		for(int i=1;i<=range;i++)
		{
			System.out.println(number+" X "+i+" = "+(number*i));
		}
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		System.out.println("Enter range up to where you want to print");
		int n1=sc.nextInt();
		mulTable(n,n1);
		
		
	}
}
