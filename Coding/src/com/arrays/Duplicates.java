package com.arrays;

import java.util.Scanner;
//Finding duplicates
public class Duplicates {
	
	    public static void main(String[] args) {

	        int arr[] = {10, 20, 30, 10,20,10};

	        System.out.println("Duplicate elements are:");

	        for (int i = 0; i < arr.length; i++) {

	            for (int j = i + 1; j < arr.length; j++) {

	                if (arr[i] == arr[j]) {
	                    System.out.println(arr[i]);
	                    break;
	                }
	            }
	        }
	    }
	}




/*public class Duplicates {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 10, 20, 10};

        System.out.println("Duplicate elements are:");

        for (int i = 0; i < arr.length; i++) {

            boolean alreadyPrinted = false;

            // check if element already printed
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
}*/
