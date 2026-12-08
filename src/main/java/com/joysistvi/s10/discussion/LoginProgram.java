package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {

        int intCounter = 0;
        Scanner scanner = new Scanner(System.in);

        String registeredEmail = "henry@gmail.com";
        String registeredPassword = "jAva";

        do {

            if (intCounter == 3) {
                System.out.println();
                System.out.println("You have reached the maximum number of invalid attempts!");
                scanner.close();
                return;
            }

            System.out.println();
            System.out.println("=== LOGIN ===");

            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("Login successful. Welcome to CodeGo");
                break;
            } else {
                System.out.println("Invalid email or password.");
                intCounter += 1;
            }

        } while (intCounter <= 3);

        scanner.close();

    }

}


