package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Computes and stores the multiplication table of a number from 6 to 9 in an array.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class MultiplicationTable6To9Array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int start = 6;
        int end = 9;
        int[] multiplicationResult = new int[end - start + 1];

        // Compute table from 6 to 9
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = start + i;
            multiplicationResult[i] = number * multiplier;
        }

        // Display stored results
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = start + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }
        input.close();
    }
}
