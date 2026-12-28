package com.capgemini.training.practiceproblems.assisted;

import java.util.Scanner;

/**
 * Calculates the area of a circle given its radius.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class CircleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read radius from the user
        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();

        if (radius < 0) {
            System.err.println("Invalid radius. Please enter a non-negative value.");
            input.close();
            System.exit(1);
        }

        // Calculate area using Math.PI
        double area = Math.PI * radius * radius;
        System.out.println("Area of the circle = " + area);
        input.close();
    }
}
