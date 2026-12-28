package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Computes BMI and weight status for a team using a 2D array for [weight, height, BMI].
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class TeamBmi2DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Error: Number of persons must be positive.");
            input.close();
            System.exit(1);
        }

        // Columns: 0 = weight (kg), 1 = height (cm), 2 = BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            double heightCm = input.nextDouble();

            if (weight <= 0 || heightCm <= 0) {
                System.err.println("Invalid input. Enter positive values.");
                i--;
                continue;
            }

            personData[i][0] = weight;
            personData[i][1] = heightCm;
            double heightMeters = heightCm / 100.0;
            personData[i][2] = weight / (heightMeters * heightMeters);

            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display results
        for (int i = 0; i < personData.length; i++) {
            System.out.printf("Person %d -> Weight: %.2f kg, Height: %.2f cm, BMI: %.2f, Status: %s%n",
                    (i + 1), personData[i][0], personData[i][1], personData[i][2], weightStatus[i]);
        }
        input.close();
    }
}
