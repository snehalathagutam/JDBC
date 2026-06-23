package com.arrays;

import java.util.Arrays;

public class ArrayReverse {

	
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6,7,8,9};
		
		int start=0;
		int end=arr.length-1;
		int temp=0;
		
		System.out.println("Original array:"+Arrays.toString(arr));
		while(start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		
		System.out.println("Reversed Array:"+Arrays.toString(arr));
		for(int a:arr) {
			System.out.print(a+" ");
		}
		
	}
}
