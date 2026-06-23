package com.patterns;

public class Pattern2 {

	public static void main(String[] args) {
		for(int i=5;i>=1;i--) {
			for(int j=5;j<=i;j--) {
				System.out.println("*");
			}
			System.out.println();
		}
	}

}
