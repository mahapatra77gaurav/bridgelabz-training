package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes the sum of numbers until 0 or a negative number is entered using break.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        // Loop infinitely until break condition is met
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double userNumber = input.nextDouble();

            if (userNumber <= 0.0) {
                break;
            }
            total += userNumber;
        }

        // Display total sum
        System.out.println("The total sum is " + total);
        input.close();
    }
}
