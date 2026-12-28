package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a given integer is an Armstrong number.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Preserve original value in a working copy
        int originalNumber = number;
        int sum = 0;

        // Extract each digit, cube it, and add to sum
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum += digit * digit * digit;
            originalNumber = originalNumber / 10;
        }

        // Compare sum of cubes with the input number
        if (number == sum) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }
        input.close();
    }
}
