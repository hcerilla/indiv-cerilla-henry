package com.joysistvi.s03.activity; // package

public class ExpenseCalculator_Activity { // class

    public static void main(String[] args) { // main method

        double dblIncome = 50000;
        double dblFoodAllowance = 15000;
        double dblTransportation = 2500;
        double dblRent = 4500;
        double dblUtilityBill = 3500;


        System.out.println("========================================");
        System.out.println("      MONTHLY EXPENSE BREAKDOWN");
        System.out.println("========================================");
        System.out.printf("Total Income      : %.2f%n", dblIncome);
        System.out.println("----------------------------------------");
        System.out.printf("Food Allowance    : %.1f%%%n", (dblFoodAllowance/dblIncome) * 100);
        System.out.printf("Transportation    : %.1f%%%n", (dblTransportation/dblIncome) * 100);
        System.out.printf("Rent              : %.1f%%%n", (dblRent/dblIncome) * 100);
        System.out.printf("Utility Bill      : %.1f%%%n", (dblUtilityBill/dblIncome) * 100);
        System.out.println("----------------------------------------");
        System.out.printf("Remaining Balance : %.2f%n", dblIncome - (dblFoodAllowance + dblTransportation + dblRent + dblUtilityBill));
        System.out.println("========================================");




        //System.out.printf("Income: %.1f%n", dblIncome);
        //System.out.printf("Income: %.2f", dblIncome);







    } // main method


} // class
