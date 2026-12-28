package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts user-entered distance in kilometers to miles.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class KmToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double km;
        double kmPerMile = 1.6;

        System.out.print("Enter distance in km: ");
        km = input.nextDouble();

        double miles = km / kmPerMile;

        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        input.close();
    }
}
