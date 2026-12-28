package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class FriendsAgeAndHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read ages
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();
        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();
        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Read heights
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();
        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();
        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        // Find youngest friend
        String youngest = "Amar";
        int minAge = amarAge;
        if (akbarAge < minAge) {
            minAge = akbarAge;
            youngest = "Akbar";
        }
        if (anthonyAge < minAge) {
            minAge = anthonyAge;
            youngest = "Anthony";
        }

        // Find tallest friend
        String tallest = "Amar";
        double maxHeight = amarHeight;
        if (akbarHeight > maxHeight) {
            maxHeight = akbarHeight;
            tallest = "Akbar";
        }
        if (anthonyHeight > maxHeight) {
            maxHeight = anthonyHeight;
            tallest = "Anthony";
        }

        System.out.println("Youngest friend is " + youngest + " with age " + minAge);
        System.out.println("Tallest friend is " + tallest + " with height " + maxHeight);
        input.close();
    }
}
