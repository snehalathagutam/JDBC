package com.arrays;

public class FindTotals2sinArray {

	public static void main(String[] args) {
		int arr[] = { 2, 23, 12, 45, 222 };
		int count=0;
		int rem;
		for (int i = 0; i < arr.length; i++) {
			int n=arr[i];
		
			while(n>0) {
				rem=n%10;
				n=n/10;
				if(rem==2) {
					count++;
				}
			}
			
		}
		System.out.println(count);
	}

}
