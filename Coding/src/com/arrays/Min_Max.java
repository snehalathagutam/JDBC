package com.arrays;

import java.util.Scanner;

public class Min_Max {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int size = sc.nextInt();
		System.out.println("Enter array Elemnets:");
		int arr[] = new int[size];
		
		
		int c1 = 0;
		int c2 = 0;
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		int min = arr[0];
		int max = arr[0];
		


		for (int i=0;i<arr.length;i++) {
			if(min>arr[i]) {
				min=arr[i];
			}
			if(arr[i]>max) {
				max=arr[i];
			}
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == min)
				c1++;
			if (arr[i] == max)
				c2++;
		}
		System.out.println("Min element:" + min + "    Occured:" + c1 + "    times");
		System.out.println("Max element:" + max + "    Occured:" + c2 + "    times");

	}

}
