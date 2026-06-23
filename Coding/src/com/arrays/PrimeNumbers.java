package com.arrays;

import java.util.Scanner;

public class PrimeNumbers {

	static boolean isPrime(int n) {
		boolean status=true;
		if(n==0||n==1) {
			status=false;
		}
		for(int i=2;i<n;i++) {
			if(n%i==0)
			{
				return false;
			}
		}
		return status;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int size=sc.nextInt();
		int []arr=new int[size];
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Prime Numbers in array");
		for(int a:arr) {
			if(isPrime(a))
			{
				System.out.print(a+" ");
			}
		}
	

	}

}
