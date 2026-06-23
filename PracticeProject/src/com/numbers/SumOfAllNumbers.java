package com.numbers;

import java.util.Scanner;

public class SumOfAllNumbers 
{
	static int sumOfNumbers(int n)
	{
		int sum=0;
		for(int i=1;i<=n;i++) {
			sum=sum+i;
		}
		
		return sum; 
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int totalSum=sumOfNumbers(n);
		System.out.println("Total sum of numbers up to "+n +": "+totalSum);
	}

}
