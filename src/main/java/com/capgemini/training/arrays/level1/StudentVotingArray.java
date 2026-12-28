package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Checks voting eligibility for 10 students using an integer array.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class StudentVotingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalStudents = 10;
        int votingAge = 18;
        int[] ages = new int[totalStudents];

        // Take age input for each student
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age for student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Validate and check voting eligibility
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.err.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= votingAge) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }
        input.close();
    }
}
