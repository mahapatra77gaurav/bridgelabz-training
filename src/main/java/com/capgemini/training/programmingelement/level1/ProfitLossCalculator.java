package com.capgemini.training.programmingelement.level1;

/**
 * Calculates profit and profit percentage based on cost price and selling price.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class ProfitLossCalculator {
    public static void main(String[] args) {
        double costPrice = 129.0;
        double sellingPrice = 191.0;

        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        System.out.println(
            "The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice +
            "\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage
        );
    }
}
