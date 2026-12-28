package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Counts down from a user-entered number to 1 using a while loop.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class RocketCountdownWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read starting countdown value
        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        // Countdown using while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
        input.close();
    }
}
