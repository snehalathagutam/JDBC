package com.numbers;

import java.util.Scanner;

public class MulOfAllNumbers {

	static int mulOfNumbers(int n) {
		int pro = 1;
		for (int i = 1; i < n; i++) {
			pro = pro * i;
		}
		return pro;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int product = mulOfNumbers(n);
		System.out.println("Product of all numbers:" + product);

	}

}
