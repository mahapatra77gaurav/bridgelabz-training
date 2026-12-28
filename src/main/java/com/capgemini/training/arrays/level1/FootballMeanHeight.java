package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Calculates the mean height of 11 football players using a double array.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class FootballMeanHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int teamSize = 11;
        double[] heights = new double[teamSize];
        double sum = 0.0;

        // Take validated height input for 11 players
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            double height = input.nextDouble();
            if (height <= 0) {
                System.err.println("Invalid height. Enter a positive value.");
                i--;
                continue;
            }
            heights[i] = height;
            sum += heights[i];
        }

        double meanHeight = sum / heights.length;
        System.out.println("Mean height of the football team = " + meanHeight);
        input.close();
    }
}
