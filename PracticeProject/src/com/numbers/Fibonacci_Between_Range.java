package com.numbers;

import java.util.Scanner;

public class Fibonacci_Between_Range {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a starting number in range");
		int r1 = sc.nextInt();
		System.out.println("Enter a eneding number in range");
		int r2 = sc.nextInt();

		int n1 = r1 - 2;//3
		int n2 = r1 - 1;//4

		System.out.println(r1+" ");
		for (int i = r1; i <= r2; i++) {
			int n3 = n1 + n2;

			if (n3 > r2) {
				break;
			}
			System.out.println(n3 + " ");

			n1 = n2;
			n2 = n3;

		}

	}
}
