package com.capgemini.training.practiceproblems.assisted;

import java.util.Scanner;

/**
 * Takes two numbers as input and prints their sum.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two numbers from the user
        System.out.print("Enter first number: ");
        double firstNumber = input.nextDouble();
        System.out.print("Enter second number: ");
        double secondNumber = input.nextDouble();

        // Compute and display the sum
        double sum = firstNumber + secondNumber;
        System.out.println("Sum = " + sum);
        input.close();
    }
}
