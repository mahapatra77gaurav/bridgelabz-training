package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Calculates bonuses (5% for > 5 years, 2% otherwise) and totals for 10 employees.
 *
 * @author Gaurav
 * @since 28-12-2026
 */
public class ZaraEmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int employeeCount = 10;
        double[] salaries = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonuses = new double[employeeCount];
        double[] newSalaries = new double[employeeCount];

        // Input salary and years of service with retry on invalid input
        for (int i = 0; i < salaries.length; i++) {
            System.out.print("Enter salary for employee " + (i + 1) + ": ");
            double salary = input.nextDouble();
            System.out.print("Enter years of service for employee " + (i + 1) + ": ");
            double years = input.nextDouble();

            if (salary <= 0 || years < 0) {
                System.err.println("Invalid input. Salary must be > 0 and years >= 0.");
                i--;
                continue;
            }
            salaries[i] = salary;
            yearsOfService[i] = years;
        }

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Calculate bonus and totals
        for (int i = 0; i < salaries.length; i++) {
            double rate = (yearsOfService[i] > 5.0) ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * rate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);
        input.close();
    }
}
