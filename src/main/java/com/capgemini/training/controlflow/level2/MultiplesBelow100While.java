package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Prints all multiples of a number below 100 using a while loop.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        if (number >= 1 && number < 100) {
            System.out.println("Multiples of " + number + " below 100:");
            int counter = 100;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }
        input.close();
    }
}
