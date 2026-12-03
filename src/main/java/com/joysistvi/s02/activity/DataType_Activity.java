package com.joysistvi.s02.activity; // package

public class DataType_Activity { // class

    public static void main(String[] args) { // main method

        // Declare and Initialize Variables
        String strStudentName = "Henry R. Cerilla II";
        char chrSection = 'B';
        byte bytAge = 47;
        short shtYrLevel = 2;
        int intEnrollCount = 1500;
        long lonPopulation = 8_000_000_000L;
        float fltBodyTemp = 36.6F;
        double dblPi = 3.14159265359;
        boolean blnStatus = true;


        // Output Routine
        System.out.println("===============================================");
        System.out.println("           JAVA DATA TYPE ACTIVITY");
        System.out.println("===============================================");
        System.out.println("Student Name (String)    : " + strStudentName);
        System.out.println("Section (char)           : " + chrSection);
        System.out.println("Student Age (byte)       : " + bytAge);
        System.out.println("Year Level (short)       : " + shtYrLevel);
        System.out.println("Enrollment Count (int)   : " + intEnrollCount);
        System.out.println("World Population (long)  : " + lonPopulation);
        System.out.println("Body Temperature (float) : " + fltBodyTemp + ' ' + '\u2103'); // u2103 is the Unicode of Degrees Celsius
        System.out.println("Exact Pi (double)        : " + dblPi);
        System.out.println("Is Java Fun? (boolean)   : " + blnStatus);
        System.out.println("===============================================");

    } // main method

} // class
