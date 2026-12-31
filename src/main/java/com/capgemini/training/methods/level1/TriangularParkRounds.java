package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class TriangularParkRounds {
    public static double calculateRounds(double side1, double side2, double side3, double targetDistanceMeters) {
        double perimeter = side1 + side2 + side3;
        return targetDistanceMeters / perimeter;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter side 1 (in meters): ");
        double side1 = scanner.nextDouble();
        System.out.print("Enter side 2 (in meters): ");
        double side2 = scanner.nextDouble();
        System.out.print("Enter side 3 (in meters): ");
        double side3 = scanner.nextDouble();
        double targetDistanceMeters = 5000.0;
        double rounds = calculateRounds(side1, side2, side3, targetDistanceMeters);
        System.out.printf("The athlete must complete %.2f rounds%n", rounds);
        scanner.close();
    }
}
