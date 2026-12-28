package com.capgemini.training.practiceproblems.self;

import java.util.Scanner;

/**
 * Computes base raised to exponent without using loops or conditionals.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class PowerCalculation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read base and exponent
        System.out.print("Enter base: ");
        double base = input.nextDouble();
        System.out.print("Enter exponent: ");
        double exponent = input.nextDouble();

        // Calculate power using Math.pow
        double result = Math.pow(base, exponent);
        System.out.println(base + " raised to the power " + exponent + " = " + result);
        input.close();
    }
}
