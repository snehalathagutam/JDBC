package com.arrays;

import java.util.Scanner;

public class SecondMin_Max {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter array size");
		int size = sc.nextInt();

		int arr[] = new int[size];
		System.out.println("Enter array elemnts");

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int min = arr[0];
		int max = arr[0];
		int smin = arr[1];
		int smax = arr[1];

		for (int a : arr) {
			if (a < min) {
				min = a;
			}
			if (a > max) {
				max = a;
			}
		}
		for (int a : arr) {
			if (a < smin && a > min) {
				smin = a;

			}

			if (a > smax && a < max) {
				smax = a;
			}
		}
		System.out.println("Min:" + min);
		System.out.println("Max:" + max);
		System.out.println("Smin:" + smin);
		System.out.println("Smax:" + smax);

	}

}
