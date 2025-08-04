package com.example.calculatesip;

public class SipCalculator {

    /**
     * Calculates SIP future value for end-of-period contributions.
     *
     * @param amount     contribution per period
     * @param annualRate annual interest rate (%)
     * @param years      total years
     * @param freq       contributions per year (12, 4, or 1)
     * @return future value
     */
    public static double calculate(double amount, double annualRate, int years, int freq) {
        double r = (annualRate / 100.0) / freq;
        int n = years * freq;
        // FV = P * [ (1 + r)^n - 1 ] / r * (1 + r)
        return amount * ((Math.pow(1 + r, n) - 1) / r) * (1 + r);
    }
}