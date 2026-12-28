package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Separates odd and even numbers from 1 to N into two separate arrays.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate natural number
        if (number < 1) {
            System.err.println("Error: Please enter a natural number (>= 1).");
            input.close();
            System.exit(1);
        }

        int maxSize = number / 2 + 1;
        int[] oddNumbers = new int[maxSize];
        int[] evenNumbers = new int[maxSize];
        int oddIndex = 0;
        int evenIndex = 0;

        // Partition numbers into odd and even arrays
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Print odd numbers
        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }
        System.out.println();

        // Print even numbers
        System.out.print("Even numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();
        input.close();
    }
}
