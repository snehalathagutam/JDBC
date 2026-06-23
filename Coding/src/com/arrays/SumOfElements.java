package com.arrays;

import java.util.Scanner;
//Find the sum of all elements in an array
public class SumOfElements {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size:");
		int size = sc.nextInt();
		int arr[] = new int[size];
		int sum=0;
		System.out.println("Enter array elemets");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int n:arr) {
			sum=sum+n;
		}
		System.out.println("Sum of elements in array:"+sum);
		

	}

}
