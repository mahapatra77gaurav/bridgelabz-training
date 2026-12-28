package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts distance from feet into yards and miles.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class FeetDistanceConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double feetPerYard = 3.0;
        double yardsPerMile = 1760.0;

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance in feet is " + distanceInFeet + " while in yards is " + distanceInYards + " and miles is " + distanceInMiles);
        input.close();
    }
}
