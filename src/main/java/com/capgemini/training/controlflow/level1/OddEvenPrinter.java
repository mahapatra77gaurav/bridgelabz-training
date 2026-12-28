package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Prints whether each number from 1 to N is odd or even.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class OddEvenPrinter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is even");
                } else {
                    System.out.println(i + " is odd");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
