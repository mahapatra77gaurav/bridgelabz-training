package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Prints all proper factors of a positive integer using a for loop.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class FactorsFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number >= 1) {
            System.out.println("Factors of " + number + " (excluding itself):");
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}
