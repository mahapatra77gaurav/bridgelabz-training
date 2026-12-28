package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Prints all multiples of a number below 100 using a backward for loop.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class MultiplesBelow100For {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        if (number >= 1 && number < 100) {
            System.out.println("Multiples of " + number + " below 100:");
            for (int i = 100; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }
        input.close();
    }
}
