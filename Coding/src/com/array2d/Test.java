package com.array2d;

public class Test {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3,},{1,2,3,},{1,2,3}};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(i==j) {
					arr[i][j]=(arr[i][j]*arr[i][j]);
				}
			}
		}
		for(int arr1[]:arr) {
			for(int a:arr1) {
				System.out.print(a);
			}
			System.out.println();
		}
	}

}
