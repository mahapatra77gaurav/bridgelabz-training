package com.capgemini.training.practiceproblems.self;

import java.util.Scanner;

/**
 * Calculates the average of three user-entered numbers.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class AverageOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read three numbers
        System.out.print("Enter first number: ");
        double firstNumber = input.nextDouble();
        System.out.print("Enter second number: ");
        double secondNumber = input.nextDouble();
        System.out.print("Enter third number: ");
        double thirdNumber = input.nextDouble();

        // Compute and display average
        double average = (firstNumber + secondNumber + thirdNumber) / 3.0;
        System.out.println("Average = " + average);
        input.close();
    }
}
