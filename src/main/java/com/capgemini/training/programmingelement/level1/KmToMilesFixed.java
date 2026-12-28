package com.capgemini.training.programmingelement.level1;

/**
 * Converts a fixed distance in kilometers to miles.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class KmToMilesFixed {
    public static void main(String[] args) {
        double distanceInKm = 10.8;
        double kmPerMile = 1.6;
        double distanceInMiles = distanceInKm / kmPerMile;

        System.out.println("The distance " + distanceInKm + " km in miles is " + distanceInMiles);
    }
}
