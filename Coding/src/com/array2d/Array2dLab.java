package com.array2d;

public class Array2dLab {

	public static void main(String[] args) {
		int arr[][] = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 }, };

		for (int i = 0; i < arr.length; i++) {
			if (i % 2 == 0) {
				for (int j = 0; j < arr.length / 2; j++) {

					if (j != i && (arr.length - 1 - j) != i) {

						int temp = arr[i][j];
						arr[i][j] = arr[i][arr.length - 1 - j];
						arr[arr.length - 1 - j][i] = temp;
					}
				}
			} else {
				for (int j = 0; j < arr.length; j++) {
					arr[i][j] = arr[i][j] * 2;
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			arr[i][i] = arr[i][i] * arr[i][i];
		}

		for (int a[] : arr) {
			for (int a1 : a) {
				System.out.print(a1 + "   ");
			}
			System.out.println();
		}
	}

}
