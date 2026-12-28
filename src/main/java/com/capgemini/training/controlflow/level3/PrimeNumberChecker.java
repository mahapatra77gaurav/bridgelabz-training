package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a given integer is a prime number.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class PrimeNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Assume prime only if greater than 1
        boolean isPrime = (number > 1);

        // Check divisibility from 2 up to number - 1
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        // Display result
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }
        input.close();
    }
}
