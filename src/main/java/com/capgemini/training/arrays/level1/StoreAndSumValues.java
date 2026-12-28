package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Stores up to 10 positive double values until 0 or negative is entered, then prints sum.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class StoreAndSumValues {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int maxSize = 10;
        double[] values = new double[maxSize];
        double total = 0.0;
        int index = 0;

        // Read values until 0/negative or array is full
        while (true) {
            if (index == maxSize) {
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double userValue = input.nextDouble();
            if (userValue <= 0.0) {
                break;
            }
            values[index] = userValue;
            index++;
        }

        // Display stored values and calculate total
        System.out.println("Stored numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(values[i]);
            total += values[i];
        }

        System.out.println("Total sum = " + total);
        input.close();
    }
}
