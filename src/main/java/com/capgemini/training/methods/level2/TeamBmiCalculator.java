package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class TeamBmiCalculator {
    public static void calculateBmi(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double weight = data[i][0];
            double heightMeters = data[i][1] / 100.0;
            data[i][2] = weight / (heightMeters * heightMeters);
        }
    }

    public static String[] getBmiStatuses(double[][] data) {
        String[] statuses = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            double bmi = data[i][2];
            if (bmi <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmi <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmi <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        return statuses;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] data = new double[10][3];
        for (int i = 0; i < data.length; i++) {
            System.out.print("Enter weight (kg) for Person " + (i + 1) + ": ");
            data[i][0] = scanner.nextDouble();
            System.out.print("Enter height (cm) for Person " + (i + 1) + ": ");
            data[i][1] = scanner.nextDouble();
        }
        calculateBmi(data);
        String[] statuses = getBmiStatuses(data);
        for (int i = 0; i < data.length; i++) {
            System.out.printf("Person %d -> Weight: %.1f, Height: %.1f cm, BMI: %.2f, Status: %s%n",
                    i + 1, data[i][0], data[i][1], data[i][2], statuses[i]);
        }
        scanner.close();
    }
}
