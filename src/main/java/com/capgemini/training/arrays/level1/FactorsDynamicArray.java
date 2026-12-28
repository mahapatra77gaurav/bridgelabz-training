package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Finds all factors of a number and stores them in a dynamically resized array.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class FactorsDynamicArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number < 1) {
            System.err.println("Error: Please enter a positive integer.");
            input.close();
            System.exit(1);
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find factors and double array capacity if full
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == maxFactor) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index] = i;
                index++;
            }
        }

        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
