package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts weight from pounds to kilograms.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double poundsPerKg = 2.2;

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        double weightInKg = weightInPounds / poundsPerKg;

        System.out.println("The weight of the person in pound is " + weightInPounds + " and in kg is " + weightInKg);
        input.close();
    }
}
