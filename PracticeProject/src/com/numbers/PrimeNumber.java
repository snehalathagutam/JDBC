package com.numbers;

import java.util.Scanner;

public class PrimeNumber {
	static boolean isPrime(int n) {
		boolean status = true;

		if (n == 0 || n == 1) {
			status = false;
		}

		for (int i = 2; i < n; i++) {
			if (n % 2 == 0) {
				status = false;
				break;
			}

		}
		return status;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a starting number");
		int r1 = sc.nextInt();
		System.out.println("Enter a ending Number");
		int r2 = sc.nextInt();
		System.out.println("Enter Position");
		int position = sc.nextInt();

		int count = 0;
		int value = 0;
		for (int i = r1; i <= r2; i++) {

			if (isPrime(i)) {
				count++;
				System.out.print(i + "-" + count + " position");
				System.out.println();
				if (position == count) {
					value = i;
				}
			}

		}
		System.out.println(position + " Position value : " + value);

	}

}
