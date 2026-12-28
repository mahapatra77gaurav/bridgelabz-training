package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Finds the side length of a square from its perimeter.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sidesOfSquare = 4;

        System.out.print("Enter perimeter of the square: ");
        double perimeter = input.nextDouble();

        double side = perimeter / sidesOfSquare;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}
