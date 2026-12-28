package com.capgemini.training.programmingelement.level1;

/**
 * Calculates Sam's average percentage mark in PCM.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class SamAverageMarks {
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalSubjects = 3;

        double averageMarks = (mathsMarks + physicsMarks + chemistryMarks) / (double) totalSubjects;

        System.out.println("Sam's average mark in PCM is " + averageMarks);
    }
}
