package com.numbers;

import java.util.Scanner;

public class Factorial_Using_Recursion {
	static int findFact(int n) {
		if (n == 1) {
			return 1;

		}

		return n * findFact(n - 1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find the factorial");
		int n = sc.nextInt();

		int factorial = findFact(n);
		System.out.println("Factoril of " + n + " : " + factorial);
	}

}
