package com.array2d;

import java.util.Arrays;

public class FindSumOfElements {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6,},{7,8,9}};
		int sum=0;
		for(int[]a:arr) {
			for(int n:a) {
				System.out.print(n+" ");
			}
			System.out.println();
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				sum=sum+arr[i][j];
			}
		}
		System.out.println("Sum of elements:"+sum);

	}

}
