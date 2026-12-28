package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes sum of n natural numbers using a for loop and compares with formula.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SumNaturalForCompare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            // Compute using formula
            int formulaSum = number * (number + 1) / 2;

            // Compute using for loop
            int loopSum = 0;
            for (int counter = 1; counter <= number; counter++) {
                loopSum += counter;
            }

            // Compare and print results
            boolean isEqual = (formulaSum == loopSum);
            System.out.println("Formula sum: " + formulaSum + ", For loop sum: " + loopSum);
            System.out.println("Are both results equal? " + isEqual);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
