package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Reverses a number by storing its digits in an array and printing in reverse order.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class ReverseNumberArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        if (number < 0) {
            System.err.println("Error: Please enter a non-negative integer.");
            input.close();
            System.exit(1);
        }

        if (number == 0) {
            System.out.println("Reversed digits: 0");
            input.close();
            return;
        }

        // Count digits
        int temp = number;
        int count = 0;
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        // Store digits (from last to first)
        int[] reversedDigits = new int[count];
        for (int i = 0; i < reversedDigits.length; i++) {
            reversedDigits[i] = number % 10;
            number /= 10;
        }

        // Display reversed digits
        System.out.print("Reversed digits: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();
        input.close();
    }
}
