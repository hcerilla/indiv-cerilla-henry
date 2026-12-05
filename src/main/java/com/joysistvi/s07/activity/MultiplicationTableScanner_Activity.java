package com.joysistvi.s07.activity; // package

import java.util.Scanner;

public class MultiplicationTableScanner_Activity { // class

    public static void main(String[] args) { // main method

        Scanner scanner = new Scanner(System.in);

        // Get user input
        System.out.print("Enter the number: ");
        int intNumber = scanner.nextInt();

        // Loop to out the multiplication table
        System.out.println("Multiplication Table of " + intNumber);
        for (int i = 1; i <= 10; i++) {

            System.out.println(intNumber + " x " + i + " = " + intNumber * i);

        }
        scanner.close();

    } // main method

} // class
