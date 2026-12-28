package com.capgemini.training.practiceproblems.self;

import java.util.Scanner;

/**
 * Converts distance from kilometers to miles.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double conversionFactor = 0.621371;

        // Read distance in kilometers
        System.out.print("Enter distance in kilometers: ");
        double kilometers = input.nextDouble();

        if (kilometers < 0) {
            System.err.println("Invalid input. Distance must be non-negative.");
            input.close();
            System.exit(1);
        }

        // Convert to miles
        double miles = kilometers * conversionFactor;
        System.out.println(kilometers + " km = " + miles + " miles");
        input.close();
    }
}
