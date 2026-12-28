package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Calculates percentage and grade for multiple students using a 2D array for marks.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class StudentGrades2DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = input.nextInt();

        if (count <= 0) {
            System.err.println("Error: Number of students must be positive.");
            input.close();
            System.exit(1);
        }

        // Columns: 0 = Physics, 1 = Chemistry, 2 = Maths
        double[][] marks = new double[count][3];
        double[] percentages = new double[count];
        String[] grades = new String[count];

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter Physics marks for student " + (i + 1) + ": ");
            double p = input.nextDouble();
            System.out.print("Enter Chemistry marks for student " + (i + 1) + ": ");
            double c = input.nextDouble();
            System.out.print("Enter Maths marks for student " + (i + 1) + ": ");
            double m = input.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.err.println("Invalid marks. Enter positive values.");
                i--;
                continue;
            }

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;

            if (percentages[i] >= 80.0) {
                grades[i] = "A";
            } else if (percentages[i] >= 70.0) {
                grades[i] = "B";
            } else if (percentages[i] >= 60.0) {
                grades[i] = "C";
            } else if (percentages[i] >= 50.0) {
                grades[i] = "D";
            } else if (percentages[i] >= 40.0) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        // Display results
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Student %d -> Physics: %.1f, Chemistry: %.1f, Maths: %.1f, Percentage: %.2f%%, Grade: %s%n",
                    (i + 1), marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
        }
        input.close();
    }
}
