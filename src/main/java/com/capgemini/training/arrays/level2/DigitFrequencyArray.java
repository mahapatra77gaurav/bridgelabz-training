package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Counts the frequency of each digit (0-9) in a given number using arrays.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class DigitFrequencyArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Error: Please enter a non-negative integer.");
            input.close();
            System.exit(1);
        }

        int[] frequency = new int[10];

        if (number == 0) {
            frequency[0] = 1;
        } else {
            // Count digits
            long temp = number;
            int count = 0;
            while (temp != 0) {
                count++;
                temp /= 10;
            }

            // Save digits in array
            int[] digits = new int[count];
            temp = number;
            for (int i = 0; i < digits.length; i++) {
                digits[i] = (int) (temp % 10);
                temp /= 10;
            }

            // Update frequency array
            for (int i = 0; i < digits.length; i++) {
                frequency[digits[i]]++;
            }
        }

        // Display non-zero digit frequencies
        System.out.println("Digit frequencies:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " : " + frequency[i]);
            }
        }
        input.close();
    }
}
