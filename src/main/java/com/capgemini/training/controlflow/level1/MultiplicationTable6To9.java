package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Prints the multiplication table of a number from 6 to 9.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class MultiplicationTable6To9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Loop from 6 through 9 and print formatted table
        for (int i = 6; i <= 9; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }
        input.close();
    }
}
