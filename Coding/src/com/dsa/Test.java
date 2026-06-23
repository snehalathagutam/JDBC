package com.dsa;

public class Test {

	public static void main(String[] args) {
		int arr[]= {1,2,8,9,4,6,4};
		int temp=0;
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length-1-i;j++) {
				if(arr[i]>arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		for(int a:arr) {
			System.out.println(a);
		}
	}

}
