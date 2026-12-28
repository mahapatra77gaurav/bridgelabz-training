package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Computes BMI and weight status for a team using parallel 1D arrays.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class TeamBmiArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int count = input.nextInt();

        if (count <= 0) {
            System.err.println("Error: Number of persons must be positive.");
            input.close();
            System.exit(1);
        }

        double[] weights = new double[count];
        double[] heights = new double[count];
        double[] bmis = new double[count];
        String[] statuses = new String[count];

        // Take inputs and compute BMI
        for (int i = 0; i < count; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            double heightCm = input.nextDouble();

            if (weight <= 0 || heightCm <= 0) {
                System.err.println("Invalid input. Enter positive values.");
                i--;
                continue;
            }

            weights[i] = weight;
            heights[i] = heightCm;
            double heightMeters = heightCm / 100.0;
            bmis[i] = weight / (heightMeters * heightMeters);

            if (bmis[i] <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmis[i] <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmis[i] <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }

        // Display results
        for (int i = 0; i < count; i++) {
            System.out.printf("Person %d -> Height: %.2f cm, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                    (i + 1), heights[i], weights[i], bmis[i], statuses[i]);
        }
        input.close();
    }
}
