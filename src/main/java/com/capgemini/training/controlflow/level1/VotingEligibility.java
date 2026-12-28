package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether a person is eligible to vote based on age.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read age from user
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Check voting eligibility threshold
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
        input.close();
    }
}
