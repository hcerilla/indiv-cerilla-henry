package com.joysistvi.s07.activity; // package

public class MultiplicationTablesNested_Activity { // class

    public static void main(String[] args) { // main method

        for(int i = 1; i <= 10; i++) { // outer for loop

            System.out.println("Multiplication Table of " + i);

            for(int j = 1; j <= 10; j++) { // inner for loop

                System.out.println(i + " x " + j + " = " + i * j);

            } // inner for loop

            System.out.println();
        } // outer for loop

    } // main method

} // class
