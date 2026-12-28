package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Stores all digits of a number by resizing the array by +10 when full,
 * then finds the largest and second-largest digits.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class LargestDigitsDynamicArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Error: Please enter a non-negative integer.");
            input.close();
            System.exit(1);
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract all digits, resizing array by +10 if needed
        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = (int) (number % 10);
            number /= 10;
            index++;
        }

        int largest = 0;
        int secondLargest = 0;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);
        input.close();
    }
}
