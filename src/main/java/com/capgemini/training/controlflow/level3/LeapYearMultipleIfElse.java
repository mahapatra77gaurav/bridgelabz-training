package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a given year (>= 1582) is a leap year using multiple if-else statements.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class LeapYearMultipleIfElse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read year from user
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        // Check Gregorian calendar start year
        if (year < 1582) {
            System.out.println("The LeapYear program only works for year >= 1582.");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        input.close();
    }
}
