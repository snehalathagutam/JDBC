package com.dsa;

public class TestBubbleSort {

	public static void main(String[] args) {
		int arr[]= {5,9,1,3,1,4,2,9,6};
		
		int temp=0;
		int c=0;
		int c1=0;
		
		for(int i=0;i<arr.length-1;i++) {
			c++;
			boolean swapped=false;
			for(int j=i+1;j<arr.length-1-i;j++) {
				c1++;
				if(arr[i]>arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					//swapped=true;
				}
//				if(!swapped) {
//					break;
//				}
			}
			
		}
		System.out.println(c);
		System.out.println(c++);
		for(int a:arr) {
			System.out.print(a+" ");
		}
		
		}

	}


