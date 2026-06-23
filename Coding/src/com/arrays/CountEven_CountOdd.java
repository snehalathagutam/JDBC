package com.arrays;

import java.util.Scanner;

//Count even and odd numbers in an array
public class CountEven_CountOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int evensum=0;
		int oddsum=0;
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int a:arr) {
			if(a%2==0) {
				evensum=evensum+a;
			}
			else {
				oddsum=oddsum+a;
			}
		}
		System.out.println("Even Sum:"+evensum);
		System.out.println("Odd Sum "+oddsum);
	}

}
