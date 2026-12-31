package com.capgemini.training.methods.level2;

import java.util.Arrays;

public class RandomArrayStats {
    public int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }
        return numbers;
    }

    public double[] findAverageMinMax(int[] numbers) {
        int min = numbers[0];
        int max = numbers[0];
        double sum = 0;
        for (int number : numbers) {
            sum += number;
            min = Math.min(min, number);
            max = Math.max(max, number);
        }
        double average = sum / numbers.length;
        return new double[]{average, min, max};
    }

    public static void main(String[] args) {
        RandomArrayStats stats = new RandomArrayStats();
        int[] numbers = stats.generate4DigitRandomArray(5);
        double[] results = stats.findAverageMinMax(numbers);
        System.out.println("Numbers: " + Arrays.toString(numbers));
        System.out.printf("Average: %.2f, Min: %.0f, Max: %.0f%n", results[0], results[1], results[2]);
    }
}
