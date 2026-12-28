package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes factorial of a natural number using a for loop.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            long factorial = 1;

            // Multiply sequentially from 1 to number
            for (int counter = 1; counter <= number; counter++) {
                factorial *= counter;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a natural number.");
        }
        input.close();
    }
}
