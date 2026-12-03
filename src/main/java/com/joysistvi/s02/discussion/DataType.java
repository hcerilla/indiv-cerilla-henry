package com.joysistvi.s02.discussion; // package

public class DataType { // class

    public static void main(String[] args) { // main method

        boolean blnIsActive = true;
        char chrMiddleInitial = 'R';
        byte bytNum  = 100;
        short shtNum2 = 200;
        int intNum3 = 10_000_000;
        long lonNum4 = 10_000_000_0000000L;
        float fltPrice = 10.56789F;
        double dblPrice2 = 69.4958764286396;
        String strFirstName = "Henry";
        String strLastName = "Cerilla II";

        System.out.println("boolean: " + blnIsActive);
        System.out.println("char: " + chrMiddleInitial);
        System.out.println("byte: " + bytNum);
        System.out.println("short: " + shtNum2);
        System.out.println("int: " + intNum3);
        System.out.println("long: " + lonNum4);
        System.out.println("float: " + fltPrice);
        System.out.println("double: " + dblPrice2);
        System.out.println("string: " + strFirstName);
        System.out.println("string: " + strLastName);

        System.out.println("Full Name: " + strLastName + ", " + strFirstName + ' ' + chrMiddleInitial + '.');

    } // main method

} // class
