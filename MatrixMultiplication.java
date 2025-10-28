package com.codegnan.multidimensional;

import java.util.Scanner;

public class MatrixMultiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input dimensions of first matrix
        System.out.print("Enter number of rows for first matrix: ");
        int r1 = scanner.nextInt();
        System.out.print("Enter number of columns for first matrix: ");
        int c1 = scanner.nextInt();

        // Input dimensions of second matrix
        System.out.print("Enter number of rows for second matrix: ");
        int r2 = scanner.nextInt();
        System.out.print("Enter number of columns for second matrix: ");
        int c2 = scanner.nextInt();

        // Check if multiplication is possible
        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible!");
            System.out.println("Columns of first matrix must equal rows of second matrix.");
            return;
        }

        // Declare matrices
        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];
        int[][] C = new int[r1][c2]; // Resultant matrix

        // Input elements for first matrix
        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = scanner.nextInt();
            }
        }

        // Input elements for second matrix
        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                B[i][j] = scanner.nextInt();
            }
        }

        // Matrix multiplication logic
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                C[i][j] = 0; // Initialize sum for each cell
                for (int k = 0; k < c1; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // Display Resultant Matrix
        System.out.println("\nResultant Matrix (Multiplication):");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();

	}

}
