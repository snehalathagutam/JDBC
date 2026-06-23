package com.numbers;

import java.util.Scanner;

public class Palindrome_Number {

	static boolean isPalindrome(int n) {
		boolean status = false;

		int temp = n;
		int rev = 0;
		while (temp > 0) {
			int rem = temp % 10;
			rev = rev +rem*10;
			temp = temp / 10;
		}
		
		if (rev == n)
			status = true;

		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = sc.nextInt();

		boolean status = isPalindrome(n);

		System.out.println(status);

	}

}
