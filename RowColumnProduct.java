package com.codegnan.multidimensional;

import java.util.Scanner;

public class RowColumnProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input the size of the 2D array
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();

        int[][] arr = new int[rows][cols];

        // Input elements of the array
        System.out.println("Enter elements of the 2D array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }

        // --- Row-wise Product ---
        System.out.println("\nRow-wise Product:");
        for (int i = 0; i < rows; i++) {
            int rowProduct = 1;
            for (int j = 0; j < cols; j++) {
                rowProduct *= arr[i][j];
            }
            System.out.println("Product of row " + (i + 1) + ": " + rowProduct);
        }

        // --- Column-wise Product ---
        System.out.println("\nColumn-wise Product:");
        for (int j = 0; j < cols; j++) {
            int colProduct = 1;
            for (int i = 0; i < rows; i++) {
                colProduct *= arr[i][j];
            }
            System.out.println("Product of column " + (j + 1) + ": " + colProduct);
        }

        scanner.close();

	}

}
