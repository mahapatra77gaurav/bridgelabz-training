package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a given integer is an Abundant number.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class AbundantNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int sum = 0;

        // Sum all proper divisors of number
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        // Check if sum of proper divisors exceeds the number
        if (sum > number) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is not an Abundant Number");
        }
        input.close();
    }
}
