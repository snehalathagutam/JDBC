package com.arrays;

import java.util.Scanner;

public class CopyArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int size=sc.nextInt();
		int arr1[]=new int[size];
		int arr2[]=new int[arr1.length];
		System.out.println("Enter array elements");
		for(int i=0;i<arr1.length;i++) {
			arr1[i]=sc.nextInt();
		}
		for(int i=0;i<arr1.length;i++) {
			arr2[i]=arr1[i];
		}
		System.out.println("Copied Array");
		for(int a:arr1) {
			System.out.print(a+" ");
		}
	}

}
