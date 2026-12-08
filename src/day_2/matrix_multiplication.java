package day_2;

public class matrix_multiplication {
	    public static void main(String[] args) {
	        // 2x3 Matrix
	        int[][] matrixA = {
	            {1, 2, 3},
	            {4, 5, 6}
	        };

	        // 3x2 Matrix
	        int[][] matrixB = {
	            {7, 8},
	            {9, 10},
	            {10, 11}
	        };

	        int rowsA = matrixA.length;       // 2
	        int colsA = matrixA[0].length;    // 3
	        int colsB = matrixB[0].length;    // 2

	        int[][] result = new int[rowsA][colsB];

	        // Multiply matrices
	        for (int i = 0; i < rowsA; i++) {
	            for (int j = 0; j < colsB; j++) {
	                for (int k = 0; k < colsA; k++) {
	                    result[i][j] += matrixA[i][k] * matrixB[k][j];
	                }
	            }
	        }

	        // Print the output
	        System.out.println("Resultant Matrix:");
	        for (int i = 0; i < rowsA; i++) {
	            for (int j = 0; j < colsB; j++) {
	                System.out.print(result[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }
	}


