package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Swaps two numbers using a temporary variable.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class SwapTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();

        double temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);
        input.close();
    }
}
