package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony using arrays.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class FriendsAgeHeightArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Take age and height inputs
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            int age = input.nextInt();
            System.out.print("Enter height of " + names[i] + ": ");
            double height = input.nextDouble();

            if (age < 0 || height <= 0) {
                System.err.println("Invalid input. Enter non-negative age and positive height.");
                i--;
                continue;
            }
            ages[i] = age;
            heights[i] = height;
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        // Find youngest and tallest
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest friend: " + names[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend: " + names[tallestIndex] + " (Height: " + heights[tallestIndex] + ")");
        input.close();
    }
}
