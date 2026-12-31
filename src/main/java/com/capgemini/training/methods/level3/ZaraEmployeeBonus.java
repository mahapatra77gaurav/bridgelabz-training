package com.capgemini.training.methods.level3;

public class ZaraEmployeeBonus {
    public static double[][] generateEmployeeData(int count) {
        double[][] data = new double[count][2];
        for (int i = 0; i < count; i++) {
            data[i][0] = (int) (Math.random() * 90000) + 10000;
            data[i][1] = (int) (Math.random() * 10) + 1;
        }
        return data;
    }

    public static double[][] calculateBonus(double[][] data) {
        double[][] updated = new double[data.length][2];
        for (int i = 0; i < data.length; i++) {
            double salary = data[i][0];
            double years = data[i][1];
            double rate = (years > 5) ? 0.05 : 0.02;
            double bonus = salary * rate;
            updated[i][0] = salary + bonus;
            updated[i][1] = bonus;
        }
        return updated;
    }

    public static void displayReport(double[][] oldData, double[][] newData) {
        double totalOld = 0, totalNew = 0, totalBonus = 0;
        System.out.println("Emp\tOld Salary\tYears\tBonus\t\tNew Salary");
        for (int i = 0; i < oldData.length; i++) {
            totalOld += oldData[i][0];
            totalNew += newData[i][0];
            totalBonus += newData[i][1];
            System.out.printf("%d\t%.2f\t%.0f\t%.2f\t\t%.2f%n",
                    i + 1, oldData[i][0], oldData[i][1], newData[i][1], newData[i][0]);
        }
        System.out.printf("TOTAL\t%.2f\t\t%.2f\t\t%.2f%n", totalOld, totalBonus, totalNew);
    }

    public static void main(String[] args) {
        double[][] employeeData = generateEmployeeData(10);
        double[][] bonusData = calculateBonus(employeeData);
        displayReport(employeeData, bonusData);
    }
}
