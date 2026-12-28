package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes sum of n natural numbers using a while loop and compares with formula.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SumNaturalWhileCompare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            // Compute using formula
            int formulaSum = number * (number + 1) / 2;

            // Compute using while loop
            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Compare and print results
            boolean isEqual = (formulaSum == loopSum);
            System.out.println("Formula sum: " + formulaSum + ", While loop sum: " + loopSum);
            System.out.println("Are both results equal? " + isEqual);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
