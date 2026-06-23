package com.array2d;

import java.util.Arrays;

public class AddingArrays {

	public static void main(String[] args) {

		int arr1[] = { 10, 20, 30, 40, 50 };
		int arr2[] = { 1, 2, 3 };

		int res[];
		
		if (arr1.length > arr2.length) {
			res = new int[arr1.length];
		} else {
			res = new int[arr2.length];
		}

		for (int i = 0; i < arr1.length; i++) {

			if (i < arr1.length && i < arr2.length) {
				res[i] = arr1[i] + arr2[i];
			}
			else if (i < arr1.length) {
				res[i] = arr1[i];
			} 

		}
		System.out.println(Arrays.toString(res));
		

	}

}
