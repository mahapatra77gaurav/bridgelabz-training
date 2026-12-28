package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates a 5% employee bonus for service greater than 5 years.
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double bonusPercentage = 5.0;
        int requiredYears = 5;

        // Read salary and years of service
        System.out.print("Enter salary (INR): ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        double bonus = 0.0;
        if (yearsOfService > requiredYears) {
            bonus = (salary * bonusPercentage) / 100.0;
        }

        System.out.println("Bonus amount is INR " + bonus);
        input.close();
    }
}
