package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Computes average percentage mark, grade, and remarks for Physics, Chemistry, and Maths.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read marks for three subjects
        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();
        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();
        System.out.print("Enter Maths marks: ");
        double maths = input.nextDouble();

        // Calculate average percentage
        double average = (physics + chemistry + maths) / 3.0;
        String grade;
        String remarks;

        // Assign grade and remarks based on percentage
        if (average >= 80.0) {
            grade = "A";
            remarks = "(Level 4, above agency-normalized standards)";
        } else if (average >= 70.0) {
            grade = "B";
            remarks = "(Level 3, at agency-normalized standards)";
        } else if (average >= 60.0) {
            grade = "C";
            remarks = "(Level 2, below, but approaching agency-normalized standards)";
        } else if (average >= 50.0) {
            grade = "D";
            remarks = "(Level 1, well below agency-normalized standards)";
        } else if (average >= 40.0) {
            grade = "E";
            remarks = "(Level 1-, too below agency-normalized standards)";
        } else {
            grade = "R";
            remarks = "(Remedial standards)";
        }

        // Display average, grade, and remarks
        System.out.println("Average Mark: " + average + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
        input.close();
    }
}
