package com.arrays;

import java.util.Arrays;

public class MovingZeros {

	public static void main(String[] args) {
		int arr[]= {2,0,5,3,9,0,1};
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				count++;
			}
		}
		if(count>0) {
			for(int i=0;i<arr.length;i++) {
				if(arr[i]==0) {
					arr[i]=arr[i+1];
				}
			}
		}
			
		System.out.println(Arrays.toString(arr));
	}

}
