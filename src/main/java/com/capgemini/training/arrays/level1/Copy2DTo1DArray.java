package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Reads a 2D matrix and copies all elements into a 1D array.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class Copy2DTo1DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = input.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.err.println("Error: Rows and columns must be positive.");
            input.close();
            System.exit(1);
        }

        int[][] matrix = new int[rows][cols];

        // Read 2D array elements
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Copy elements into 1D array
        int[] flattened = new int[rows * cols];
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                flattened[index] = matrix[i][j];
                index++;
            }
        }

        // Display 1D array
        System.out.print("1D Array elements: ");
        for (int i = 0; i < flattened.length; i++) {
            System.out.print(flattened[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
