package com.dsa;

import java.util.Arrays;
import java.util.Scanner;

public class RightRotation {

	static void arrayRotation(int arr[], int n) {

		int start = 0;
		int end = arr.length - 1;

		if (n < arr.length) {

			arrayReverse(arr, start, end);

			arrayReverse(arr, start, n - 1);

			arrayReverse(arr, n, end);
		} else {
			int n1 = n % arr.length;
			arrayReverse(arr, start, end);

			arrayReverse(arr, start, n1 - 1);

			arrayReverse(arr, n1, end);
		}

	}

	static void arrayReverse(int arr[], int start, int end) {

		int temp = 0;
		while (start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
//		for(int a:arr) {
//			System.out.println(a);
//		}
	}

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter how many times you want to rotate");
		int r = sc.nextInt();

		arrayRotation(arr, r);

		System.out.println(Arrays.toString(arr));

	}

}
