package com.capgemini.training.practiceproblems.self;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate, and time.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read principal, rate, and time
        System.out.print("Enter Principal amount: ");
        double principal = input.nextDouble();
        System.out.print("Enter Rate of interest (%): ");
        double rate = input.nextDouble();
        System.out.print("Enter Time (in years): ");
        double time = input.nextDouble();

        if (principal < 0 || rate < 0 || time < 0) {
            System.err.println("Invalid input. Values must be non-negative.");
            input.close();
            System.exit(1);
        }

        // Calculate simple interest
        double simpleInterest = (principal * rate * time) / 100.0;
        System.out.println("Simple Interest = " + simpleInterest);
        input.close();
    }
}
