package com.java8features;

import java.util.Scanner;

@FunctionalInterface
interface AdditionIn {
	int add(int a, int b);
}

public class AddLamda {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AdditionIn add = (a, b) -> {
			System.out.println("Enter a number");
			a = sc.nextInt();
			System.out.println("Enter b number");
			b = sc.nextInt();

			return a + b;
		};
		System.out.println(add.add(0, 0));
	}

}
