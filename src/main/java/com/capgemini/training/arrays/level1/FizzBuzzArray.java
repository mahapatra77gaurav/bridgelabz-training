package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Stores FizzBuzz results from 0 to N in a String array and displays each position.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Error: Please enter a positive integer.");
            input.close();
            System.exit(1);
        }

        String[] results = new String[number + 1];

        // Populate FizzBuzz results from 0 to number
        for (int i = 0; i < results.length; i++) {
            if (i == 0) {
                results[i] = "0";
            } else if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display results with positions
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }
        input.close();
    }
}
