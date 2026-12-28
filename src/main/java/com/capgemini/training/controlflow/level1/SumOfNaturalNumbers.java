package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks if a number is a natural number and computes the sum using formula.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Verify natural number (positive integer)
        if (number >= 1) {
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
