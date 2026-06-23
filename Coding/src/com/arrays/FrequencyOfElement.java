package com.arrays;

public class FrequencyOfElement {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,5,6,2,1,5,7,9};
		
		for(int i=0;i<arr.length;i++) {
			//int n=arr[i];
			int count=1;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]==arr[i]) {
					count++;
				}
				
			}
			
		}
		

	}

}
