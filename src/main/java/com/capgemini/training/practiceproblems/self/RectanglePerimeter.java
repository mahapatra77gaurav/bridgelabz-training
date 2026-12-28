package com.capgemini.training.practiceproblems.self;

import java.util.Scanner;

/**
 * Calculates the perimeter of a rectangle given its length and width.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class RectanglePerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read length and width
        System.out.print("Enter length of the rectangle: ");
        double length = input.nextDouble();
        System.out.print("Enter width of the rectangle: ");
        double width = input.nextDouble();

        if (length < 0 || width < 0) {
            System.err.println("Invalid input. Length and width must be non-negative.");
            input.close();
            System.exit(1);
        }

        // Calculate perimeter
        double perimeter = 2.0 * (length + width);
        System.out.println("Perimeter of the rectangle = " + perimeter);
        input.close();
    }
}
