package com.capgemini.training.practiceproblems.assisted;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder given its radius and height.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class CylinderVolume {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read radius and height
        System.out.print("Enter the radius of the cylinder: ");
        double radius = input.nextDouble();
        System.out.print("Enter the height of the cylinder: ");
        double height = input.nextDouble();

        if (radius < 0 || height < 0) {
            System.err.println("Invalid input. Radius and height must be non-negative.");
            input.close();
            System.exit(1);
        }

        // Calculate volume using Math.PI
        double volume = Math.PI * radius * radius * height;
        System.out.println("Volume of the cylinder = " + volume);
        input.close();
    }
}
