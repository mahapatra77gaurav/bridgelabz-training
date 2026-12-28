package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts height from centimeters into feet and inches.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        System.out.print("Enter height in cm: ");
        double heightInCm = input.nextDouble();

        double totalInches = heightInCm / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches % inchesPerFoot;

        System.out.println("Your Height in cm is " + heightInCm + " while in feet is " + feet + " and inches is " + remainingInches);
        input.close();
    }
}
