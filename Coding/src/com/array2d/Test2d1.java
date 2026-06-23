package com.array2d;

public class Test2d1 {
	

	    public static void main(String[] args) {

	        int[][] a = {
	                {1, 2, 3, 4},
	                {5, 6, 7, 8},
	                {9, 10, 11, 12},
	                {13, 14, 15, 16}
	        };

	        int n = a.length;

	        for (int i = 0; i < n; i++) {
	        	

	            if (i % 2 == 0) { // even row

	                for (int j = 0; j < n / 2; j++) {
	                	
	                	if(i==0&&j==0) {
	                		int temp = a[i][j];
	                        a[i][j] = a[i][n - 1 - j];
	                        a[i][n - 1 - j] = temp;
	                	}

	                    if (j != i && (n - 1 - j) != i) {

	                        int temp = a[i][j];
	                        a[i][j] = a[i][n - 1 - j];
	                        a[i][n - 1 - j] = temp;
	                    }
	                }

	            } else { // odd row

	                for (int j = 0; j < n; j++) {

	                    if (j != i) {
	                        a[i][j] *= 2;
	                    }
	                }
	            }
	        }

	        // Square diagonal elements
	        for (int i = 0; i < n; i++) {
	            a[i][i] *= a[i][i];
	        }

	        // Print matrix
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                System.out.print(a[i][j] + "\t");
	            }
	            System.out.println();
	        }
	    }
	}

	
	
	/*public class MatrixDemo {
    public static void main(String[] args) {

        int[][] a = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        int n = a.length;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) { // even row -> reverse

                for (int j = 0; j < n / 2; j++) {
                    int temp = a[i][j];
                    a[i][j] = a[i][n - 1 - j];
                    a[i][n - 1 - j] = temp;
                }

            } else { // odd row -> double

                for (int j = 0; j < n; j++) {
                    a[i][j] *= 2;
                }
            }
        }

        // Square diagonal elements
        for (int i = 0; i < n; i++) {
            a[i][i] *= a[i][i];
        }

        // Print matrix
        for (int[] row : a) {
            for (int value : row) {
                System.out.print(value + "\t");
            }
            System.out.println();
        }
    }
}*/


