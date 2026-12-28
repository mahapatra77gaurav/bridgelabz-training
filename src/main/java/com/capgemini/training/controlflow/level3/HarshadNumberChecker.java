package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a given integer is a Harshad number.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class HarshadNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int tempNumber = number;
        int sum = 0;

        // Compute sum of digits
        while (tempNumber != 0) {
            int digit = tempNumber % 10;
            sum += digit;
            tempNumber = tempNumber / 10;
        }

        // Check divisibility by digit sum
        if (sum != 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }
        input.close();
    }
}
