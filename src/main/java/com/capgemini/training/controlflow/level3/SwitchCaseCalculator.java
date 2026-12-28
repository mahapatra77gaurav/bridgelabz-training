package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Performs basic arithmetic operations using a switch-case statement.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SwitchCaseCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two operands and operator
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        System.out.print("Enter second number: ");
        double second = input.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Perform operation based on operator
        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;
            case "-":
                System.out.println("Result: " + (first - second));
                break;
            case "*":
                System.out.println("Result: " + (first * second));
                break;
            case "/":
                if (second != 0) {
                    System.out.println("Result: " + (first / second));
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;
            default:
                System.out.println("Invalid Operator");
                break;
        }
        input.close();
    }
}
