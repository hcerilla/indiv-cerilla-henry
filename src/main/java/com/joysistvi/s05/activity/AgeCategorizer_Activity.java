package com.joysistvi.s05.activity; // package

public class AgeCategorizer_Activity { // class

    public static void main(String[] args) { // main method

        // declaration and initialization of variables
        int intAge = 24;
        String strCategory = "";

        // check for valid age
        if (intAge < 0 || intAge > 100) {

            System.out.println("=========================================");
            System.out.println("\t\tAGE CATEGORIZER ACTIVITY");
            System.out.println("=========================================");
            System.out.println("Invalid Age");
            System.out.println("=========================================");
            return;
        }

        if (intAge <= 2) {
            strCategory = "Baby";
        } else if (intAge <= 12) {
            strCategory = "Child";
        } else if (intAge <= 19) {
            strCategory = "Teenager";
        } else if (intAge <= 29) {
            strCategory = "Young Adult";
        } else if (intAge <= 59) {
            strCategory = "Adult";
        } else if (intAge <= 100) {
            strCategory = "Senior";
        }

        // Output routine
        System.out.println("=========================================");
        System.out.println("\t\tAGE CATEGORIZER ACTIVITY");
        System.out.println("=========================================");
        System.out.println("Age      : " + intAge);
        System.out.println("Category : " + strCategory);
        System.out.println("=========================================");

    } // main method

} // class
