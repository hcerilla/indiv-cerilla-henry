package com.joysistvi.s13.activity; // package

import java.util.Scanner;

public class Main { // class

    public static void main(String[] args) { // main method

        Scanner scanner = new Scanner(System.in);

        String strFirstName = "";
        String strMiddleName = "";
        String strLastName = "";
        String strAddress = "";
        String strEmail = "";
        String strPassword = "";

        System.out.println("*** User Registration ***");
        System.out.println("Please enter the details below:\n");
        System.out.print("Enter first name: ");
        strFirstName = scanner.nextLine().trim();
        System.out.print("Enter middle name: ");
        strMiddleName = scanner.nextLine().trim();
        System.out.print("Enter last name: ");
        strLastName = scanner.nextLine().trim();
        System.out.print("Enter address: ");
        strAddress = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        strEmail = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        strPassword = scanner.nextLine().trim();

        UserAccount userAccount = new UserAccount(strFirstName,strMiddleName,strLastName,strAddress,strEmail,strPassword);
        userAccount.setEmail(strEmail);
        userAccount.setPassword(strPassword);

        System.out.println();
        System.out.println(userAccount);

    } // main method

} // class
