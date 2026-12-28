package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks if a given number is divisible by 5.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class DivisibleByFive {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility by 5
        boolean isDivisible = (number % 5 == 0);

        // Display result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
        input.close();
    }
}
