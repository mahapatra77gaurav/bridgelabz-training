package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes the sum of numbers entered by the user until 0 is entered.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize total and read first input
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double userNumber = input.nextDouble();

        // Accumulate until user enters 0
        while (userNumber != 0.0) {
            total += userNumber;
            System.out.print("Enter a number (0 to stop): ");
            userNumber = input.nextDouble();
        }

        // Display total sum
        System.out.println("The total sum is " + total);
        input.close();
    }
}
