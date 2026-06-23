package com.dsa;

public class TestSelectionSort {
	public static void main(String[] args) {
		int arr[]= {1,9,2,3,8,4};
		int temp=0;
		int c1=0;
		int c2=0;
		
		for(int i=0;i<arr.length-1;i++) {
			
			int minIndex=i;
			c1++;
			for(int j=i+1;j<arr.length;j++) {
				c2++;
				if(arr[j]<arr[minIndex]) {
					minIndex=j;
					
				}
			}
			temp=arr[i];
			arr[i]=arr[minIndex];
			arr[minIndex]=temp;
			
		}
		for(int a:arr) {
			System.out.print(a+" ");
		}
		System.out.println();
		System.out.println(c1);
		System.out.println(c2);
	}

}
