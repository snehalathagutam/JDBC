package com.arrays;

import java.util.Scanner;
//Find the average of array elements
public class AverageOfElements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int count=0;
		int sum=0;
		int avg=0;
		System.out.println("Enter arrays elements:");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int n:arr) {
			sum=sum+n;
			count++;
		}
		avg=sum/count;
		
		System.out.println("Average of elements:"+avg);
		
	}

}
