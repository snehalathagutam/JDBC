package com.labpractice;

import java.util.Scanner;

public class PerfectNumber {

	static boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;

		for (int i = 1; i <= n/2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		if (sum == n) {
			status = true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		boolean result = isPerfect(n);

		if (result) {
			System.out.println("Given number is Perfect");
		} else {
			System.out.println("Given number is Not Perfect");
		}

	}

}
