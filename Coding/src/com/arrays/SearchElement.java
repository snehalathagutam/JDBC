package com.arrays;

import java.util.Scanner;
//Search an element in an array
public class SearchElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENtre array size");
		int size = sc.nextInt();
		int arr[] = new int[size];

		System.out.println("ENter array elements:");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter element to search");
		int ele=sc.nextInt();
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==ele)
			{
				System.out.println("Element found at index:"+i);
				break;
			}
			else {
			if(i==arr.length-1) {
				System.out.println("Element not found");
			}}
		}
		
	}

}
