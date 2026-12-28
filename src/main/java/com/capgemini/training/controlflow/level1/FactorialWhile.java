package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes factorial of a positive integer using a while loop.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number >= 1) {
            long factorial = 1;
            int counter = 1;

            // Multiply sequentially from 1 to number
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}
