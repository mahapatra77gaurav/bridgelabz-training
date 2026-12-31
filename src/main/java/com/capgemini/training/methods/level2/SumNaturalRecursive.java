package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class SumNaturalRecursive {
    public static int sumRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumRecursive(n - 1);
    }

    public static int sumFormula(int n) {
        return (n * (n + 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number (n): ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Not a natural number");
            scanner.close();
            return;
        }
        int recSum = sumRecursive(n);
        int formSum = sumFormula(n);
        System.out.println("Recursive Sum: " + recSum);
        System.out.println("Formula Sum: " + formSum);
        System.out.println("Both are equal: " + (recSum == formSum));
        scanner.close();
    }
}
