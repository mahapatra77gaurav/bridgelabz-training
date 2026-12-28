package com.capgemini.training.practiceproblems.assisted;

import java.util.Scanner;

/**
 * Converts temperature from Celsius to Fahrenheit.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Convert to Fahrenheit using floating-point division
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
        input.close();
    }
}
