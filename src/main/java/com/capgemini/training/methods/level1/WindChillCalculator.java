package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class WindChillCalculator {
    public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter temperature (in Fahrenheit): ");
        double temperature = scanner.nextDouble();
        System.out.print("Enter wind speed (in mph): ");
        double windSpeed = scanner.nextDouble();
        WindChillCalculator calculator = new WindChillCalculator();
        double windChill = calculator.calculateWindChill(temperature, windSpeed);
        System.out.printf("Wind Chill Temperature: %.2f%n", windChill);
        scanner.close();
    }
}
