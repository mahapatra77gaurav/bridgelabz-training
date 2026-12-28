package com.capgemini.training.programmingelement.level1;

/**
 * Computes discounted amount and final university fee using fixed values.
 *
 * @author Gaurav
 * @since 23-12-2026
 */
public class CourseFeeDiscountFixed {
    public static void main(String[] args) {
        double fee = 125000.0;
        double discountPercent = 10.0;

        double discount = (fee * discountPercent) / 100;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
    }
}
