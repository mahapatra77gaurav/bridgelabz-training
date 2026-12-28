package com.capgemini.training.programmingelement.level1;

/**
 * Divides pens equally among students and finds the remaining pens.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class PenDistribution {
    public static void main(String[] args) {
        int totalPens = 14;
        int totalStudents = 3;

        int pensPerStudent = totalPens / totalStudents;
        int remainingPens = totalPens % totalStudents;

        System.out.println("The Pen Per Student is " + pensPerStudent + " and the remaining pen not distributed is " + remainingPens);
    }
}
