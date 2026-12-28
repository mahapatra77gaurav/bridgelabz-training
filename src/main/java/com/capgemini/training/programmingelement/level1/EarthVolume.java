package com.capgemini.training.programmingelement.level1;

/**
 * Computes the volume of Earth in cubic kilometers and cubic miles.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class EarthVolume {
    public static void main(String[] args) {
        double radiusInKm = 6378.0;
        double kmPerMile = 1.6;
        double pi = Math.PI;

        double volumeInKm3 = (4.0 / 3.0) * pi * Math.pow(radiusInKm, 3);
        double radiusInMiles = radiusInKm / kmPerMile;
        double volumeInMiles3 = (4.0 / 3.0) * pi * Math.pow(radiusInMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is " + volumeInKm3 + " and cubic miles is " + volumeInMiles3);
    }
}
