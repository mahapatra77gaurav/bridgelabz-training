package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the area of a triangle in square inches and square centimeters.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double cmPerInch = 2.54;

        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        double areaInSqInches = 0.5 * base * height;
        double areaInSqCm = areaInSqInches * cmPerInch * cmPerInch;

        System.out.println("The area of the triangle is " + areaInSqInches + " square inches and " + areaInSqCm + " square centimeters");
        input.close();
    }
}
