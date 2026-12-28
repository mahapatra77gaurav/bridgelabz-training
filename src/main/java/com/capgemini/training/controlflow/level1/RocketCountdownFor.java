package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Counts down from a user-entered number to 1 using a for loop.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read starting countdown value
        System.out.print("Enter countdown starting number: ");
        int startValue = input.nextInt();

        // Countdown using for loop
        for (int counter = startValue; counter >= 1; counter--) {
            System.out.println(counter);
        }
        input.close();
    }
}
