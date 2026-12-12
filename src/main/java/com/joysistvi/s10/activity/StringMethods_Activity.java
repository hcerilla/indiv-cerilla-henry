package com.joysistvi.s10.activity; // package

public class StringMethods_Activity { // class

    public static void main(String[] args) { // main method

        String strResult;

        String strEmail = "henry@gmail.com";
        System.out.println("==============================================================");
        System.out.println("\t\t\t\tcontains() method");
        System.out.println("Implementation: Checking if Email Address is valid");
        System.out.println("Sample Email Address: henry@gmail.com");
        System.out.println();

        if (strEmail.contains("@")) {
            strResult = "Email is Valid";
        } else {
            strResult = "Email is not Valid";
        }

        System.out.println("Result: " + strResult);
        System.out.println("==============================================================");

        System.out.println();

        String strFilename = "henrypic.jpg";
        System.out.println("==============================================================");
        System.out.println("\t\t\t\tendsWith() method");
        System.out.println("Implementation: Check if the file is valid");
        System.out.println("Sample Filename: IDPicture.jpg");
        System.out.println();

        if (strFilename.endsWith(".jpg")) {
            strResult = "Valid File";
        } else {
            strResult = "Invalid File";
        }

        System.out.println("Result: " + strResult);
        System.out.println("==============================================================");

        System.out.println();

        String strURL = "https://www.henry.com/";
        System.out.println("==============================================================");
        System.out.println("\t\t\t\tstartsWith() method");
        System.out.println("Implementation: Check if Site is secured");
        System.out.println("Sample URL: https://www.henry.com/");
        System.out.println();

        if (strURL.startsWith("https://")) {
            strResult = "Secured Website";
        } else {
            strResult = "Not a Secured Website";
        }

        System.out.println("Result: " + strResult);
        System.out.println("==============================================================");

        System.out.println();

        /* INDEXOF tbd
        String strURL = "https://www.henry.com/";
        System.out.println("==============================================================");
        System.out.println("\t\t\t\tstartsWith() method");
        System.out.println("Implementation: Check if Site is secured");
        System.out.println("Sample URL: https://www.henry.com/");
        System.out.println();

        if (strURL.startsWith("https://")) {
            strResult = "Secured Website";
        } else {
            strResult = "Not a Secured Website";
        }

        System.out.println("Result: " + strResult);
        System.out.println("==============================================================");

        System.out.println();
         */

        String strInput = "       Henry R. Cerilla      ";
        System.out.println("==============================================================");
        System.out.println("\t\t\t\ttrim() method");
        System.out.println("Implementation: Cleanup the data entry form input");
        System.out.println("Sample Name:        Henry R. Cerilla      ");
        System.out.println();

        strResult = strInput.trim();
        System.out.println("Cleanup Data: " + strResult);
        System.out.println("==============================================================");

        System.out.println();

        String strName = "Henry";
        String strHome = "Cavite City";
        String strTemplate = "Hi I'm [Name] and my hometown is [Place].";
        System.out.println("==============================================================");
        System.out.println("\t\t\t\treplace() method");
        System.out.println("Implementation: Replace values on the template");
        System.out.println("Sample Template: Hi I'm [Name] and my hometown is [Place].");
        System.out.println();

        strResult = strTemplate.replace("[Name]", strName);
        strResult = strResult.replace("[Place]", strHome);
        System.out.println("Cleanup Data: " + strResult);
        System.out.println("==============================================================");

        System.out.println();

        /*
        String strName = "Henry";
        String strHome = "Cavite City";
        String strTemplate = "Hi I'm [Name] and my hometown is [Place].";
        System.out.println("==============================================================");
        System.out.println("\t\t\t\ttoCharArray() method");
        System.out.println("Implementation: Replace values on the template");
        System.out.println("Sample Template: Hi I'm [Name] and my hometown is [Place].");
        System.out.println();

        strResult = strTemplate.replace("[Name]", strName);
        strResult = strResult.replace("[Place]", strHome);
        System.out.println("Cleanup Data: " + strResult);
        System.out.println("==============================================================");

        System.out.println();
         */



    } // main method

} // class
