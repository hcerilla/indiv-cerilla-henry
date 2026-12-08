package com.joysistvi.s08.activity; // package

import java.util.Scanner;

public class SingleDimensionalArray_Activity { // class

    public static void main(String[] args) { // main method

        Scanner scanner = new Scanner(System.in);

        int[] intArrNumber = new int[5];
        int intSum = 0;
        int intHigh = 0;
        int intLow = 0;

        double dblAverage = 0;

        for (int i = 0; i < intArrNumber.length; i++) { // for loop

            System.out.print("Enter number " + (i + 1) + ": ");
            intArrNumber[i] = scanner.nextInt();

            intSum += intArrNumber[i];

            if (intArrNumber[i] > intHigh) {
                intHigh = intArrNumber[i];
            }
        } // for loop

        intLow = intArrNumber[0];
        for (int i = 1; i < intArrNumber.length; i++) { // get the lowest number

            if (intArrNumber[i] < intLow) {
                intLow = intArrNumber[i];
            }
        } // get the lowest number

        System.out.println();
        System.out.print("Numbers entered : ");
        for (int i = 0; i < intArrNumber.length; i++) {

            System.out.print(intArrNumber[i] + " ");
        }

        System.out.println();
        System.out.println("Sum: " + intSum);
        dblAverage = intSum / intArrNumber.length;
        System.out.printf("Average: %.1f\n", dblAverage);
        System.out.println("Highest number: " + intHigh);
        System.out.println("Lowest number: " + intLow);
        
    } // main method

} // class
