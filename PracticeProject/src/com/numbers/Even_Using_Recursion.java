package com.numbers;

import java.util.Scanner;

public class Even_Using_Recursion {

	static void isEven(int n) {
		if(n==1) {
			System.out.println("Odd");
			return;
		}
		if(n==0) {
			System.out.println("Even");
			return;
		}
		isEven(n-2);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check even or not:");
		int n = sc.nextInt();
		isEven(n);

	}

}
