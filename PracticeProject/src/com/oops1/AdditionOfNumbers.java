package com.oops1;

import java.util.Scanner;

public class AdditionOfNumbers {

	static int sumOfNum(int a, int b) {

		return a + b;
	}

	static int sumOfNum(int a, int b, int c) {
		return a + b + c;

	}

	static int sumOfNum(int a, int b, int c, int d) {
		return a + b + c + d;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int sum = sumOfNum(2, 2, 2);
		System.out.println(sum);
	}

}
