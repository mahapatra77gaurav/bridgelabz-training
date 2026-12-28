package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Calculates Body Mass Index (BMI) and determines weight status.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class BmiCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read weight in kg and height in cm
        System.out.print("Enter weight (in kg): ");
        double weight = input.nextDouble();
        System.out.print("Enter height (in cm): ");
        double heightCm = input.nextDouble();

        // Convert height to meters and calculate BMI
        double heightMeters = heightCm / 100.0;
        double bmi = weight / (heightMeters * heightMeters);
        String status;

        // Determine weight status
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        // Display BMI and status
        System.out.println("BMI is " + bmi + " and Status is " + status);
        input.close();
    }
}
