package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Stores and prints the multiplication table (1 to 10) of a number using an array.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class MultiplicationTableArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int tableSize = 10;
        int[] table = new int[tableSize];

        // Store multiplication results from 1 to 10
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }

        // Display results
        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + table[i]);
        }
        input.close();
    }
}
