package com.joysistvi.s13.activity; // package

import java.util.Scanner;

public class Main { // class

    public static void main(String[] args) { // main method

        Scanner scanner = new Scanner(System.in);

        String strEmail = "";
        String strPassword = "";

        UserAccount input = new UserAccount();

        System.out.println("*** User Registration ***");
        System.out.println("Please enter the details below:\n");

        System.out.print("Enter first name: ");
        input.setFirstName(scanner.nextLine().trim());

        System.out.print("Enter middle name: ");
        input.setMiddleName(scanner.nextLine().trim());

        System.out.print("Enter last name: ");
        input.setLastName(scanner.nextLine().trim());

        System.out.print("Enter address: ");
        input.setAddress(scanner.nextLine().trim());

        System.out.print("Enter email: ");
        strEmail = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        strPassword = scanner.nextLine().trim();

        UserAccount userAccount = new UserAccount(input.getFirstName(), input.getMiddleName(), input.getLastName(), input.getAddress(), strEmail, strPassword);

        System.out.println();
        System.out.println(userAccount);

        scanner.close();

    } // main method

} // class
