package com.joysistvi.s11.activity; // package

public class MathMethods_Activity { // class

    public static void main(String[] args) { // main method

        int intAbsNum = -456;
        int intMaxMinNum1 = 300, intMaxMinNum2 = 500;
        int intPowBase = 10, intPowExp = 2;
        int intSqrtNum = 500;
        double dblRoundNum = 89.32;
        double dblCeilNum = 3.14;
        double dblFloorNum = 8.65;
        int intRandomNum = 42;
        int intExpNum = 10;

        System.out.println("Math.abs(): " + Math.abs(intAbsNum));
        System.out.println("Math.max(): " + Math.max(intMaxMinNum1, intMaxMinNum2));
        System.out.println("Math.min(): " + Math.min(intMaxMinNum1, intMaxMinNum2));
        System.out.println("Math.pow(): " + Math.pow(intPowBase, intPowExp));
        System.out.println("Math.sqrt(): " + Math.sqrt(intSqrtNum));
        System.out.println("Math.round(): " + Math.round(dblRoundNum));
        System.out.println("Math.ceil(): " + Math.ceil(dblCeilNum));
        System.out.println("Math.floor(): " + Math.floor(dblFloorNum));
        System.out.println("Math.random(): " + (Math.random() * intRandomNum) + 1);
        System.out.println("Math.exp(): " + Math.exp(intExpNum));

        System.out.println();
        System.out.println("Lotto Number Generator: " + Math.round((Math.random() * intRandomNum) + 1) + " " + Math.round((Math.random() * intRandomNum) + 1) + " " + Math.round((Math.random() * intRandomNum) + 1) + " " + Math.round((Math.random() * intRandomNum) + 1) + " " + Math.round((Math.random() * intRandomNum) + 1) + " " + Math.round((Math.random() * intRandomNum) + 1));
    } // main method

} // class
