package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class ArrayNumberAnalyzer {
    public static boolean isPositive(int number) {
        return number >= 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        for (int number : numbers) {
            if (isPositive(number)) {
                System.out.println(number + " is Positive and " + (isEven(number) ? "Even" : "Odd"));
            } else {
                System.out.println(number + " is Negative");
            }
        }
        int cmp = compare(numbers[0], numbers[numbers.length - 1]);
        if (cmp == 1) {
            System.out.println("First element is greater than last element");
        } else if (cmp == 0) {
            System.out.println("First element is equal to last element");
        } else {
            System.out.println("First element is less than last element");
        }
        scanner.close();
    }
}
