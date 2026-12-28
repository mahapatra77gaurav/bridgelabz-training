package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks if the first of three numbers is the smallest.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SmallestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read three numbers from user
        System.out.print("Enter number 1: ");
        int number1 = input.nextInt();
        System.out.print("Enter number 2: ");
        int number2 = input.nextInt();
        System.out.print("Enter number 3: ");
        int number3 = input.nextInt();

        // Check if number1 is strictly or equally smaller than the other two
        boolean isFirstSmallest = (number1 <= number2 && number1 <= number3);

        // Print result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);
        input.close();
    }
}
