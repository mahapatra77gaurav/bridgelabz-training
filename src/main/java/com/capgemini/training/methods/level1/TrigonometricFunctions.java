package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class TrigonometricFunctions {
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        return new double[]{Math.sin(radians), Math.cos(radians), Math.tan(radians)};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter angle (in degrees): ");
        double angle = scanner.nextDouble();
        TrigonometricFunctions trig = new TrigonometricFunctions();
        double[] results = trig.calculateTrigonometricFunctions(angle);
        System.out.printf("Sin: %.4f, Cos: %.4f, Tan: %.4f%n", results[0], results[1], results[2]);
        scanner.close();
    }
}
