package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static int calculateSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number (n): ");
        int n = scanner.nextInt();
        System.out.println("Sum: " + calculateSum(n));
        scanner.close();
    }
}
