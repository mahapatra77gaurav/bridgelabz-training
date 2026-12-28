package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Counts the number of digits in a given integer.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class DigitCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        int count = 0;

        // Handle 0 as a 1-digit number
        if (number == 0) {
            count = 1;
        } else {
            int tempNumber = number;
            while (tempNumber != 0) {
                tempNumber = tempNumber / 10;
                count++;
            }
        }

        // Display total digit count
        System.out.println("The number of digits in " + number + " is " + count);
        input.close();
    }
}
