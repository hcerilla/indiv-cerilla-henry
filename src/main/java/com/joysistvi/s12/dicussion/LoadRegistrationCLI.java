package com.joysistvi.s12.dicussion; // package

import java.util.Scanner;

public class LoadRegistrationCLI { // class

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) { // main method

        // int mainChoice = getInput("Enter a choice: ");

        dialUssdCode();

    } // main method


    // Start: METHODS ==========================================

    static void dialUssdCode() {

        String strUSSDCode;

        clearScreen();
        do {

            System.out.println();
            System.out.println("Dial *143# to access Globe Services");
            System.out.print("Enter USSD Code: ");
            strUSSDCode = scanner.nextLine();

            if (strUSSDCode.equals("*143#")) { // correct Code

                promptMainMen();

            } //IF: correct strUSSDCode

        } while(strUSSDCode != "*143#"); // outer DO WHILE



    } // method: dialUssdCode

    static void promptMainMen() {

        int intChoice, intChoicePromo, intChoiceSub;

        do { // Load Registration
            System.out.println();
            System.out.println("\t* Load Registration *");
            System.out.println("[1] Go+");
            System.out.println("[2] Go");
            System.out.println("[3] GoExtra");
            System.out.println("[4] UNLI 5G");
            System.out.println("[5] ALLNET");
            intChoice = getInput("Enter a choice: ");

            switch (intChoice) {
                case 1: goPlusPromo();
                case 2: goPromo();
                case 3: goExtraPromo();
                case 4: unli5GPromo();
                case 5: allNetPromo();
            }

            /*
            if (intChoice == 1) { // Go+

                do {
                    System.out.println();
                    strPromoSelected = "*** Go+ Promos ***";
                    System.out.println("\t*** Go+ Promos ***");
                    System.out.println("[1] Go+99");
                    System.out.println("[2] Go+129");
                    System.out.println("[3] Go+149");
                    System.out.print("Enter a choice: ");
                    intChoicePromo = scanner.nextInt();

                } while (intChoicePromo < 1 || intChoicePromo > 3);

                switch (intChoicePromo) {
                    case 1:
                        strPromoSelected = "*** Go+99 Promos ***";
                        strPromoDetails = "-> Get 8 GB for all sites + 8GB";
                        break;
                    case 2:
                        strPromoSelected = "*** Go+129 Promos ***";
                        strPromoDetails = "-> Get 16 GB for all sites + 16GB";
                        break;
                    case 3:
                        strPromoSelected = "*** Go+149 Promos ***";
                        strPromoDetails = "-> Get 32 GB for all sites + 32GB";
                        break;
                }

            } else if (intChoice == 2) { // Go

                do {
                    System.out.println();
                    strPromoSelected = "*** Go Promos ***";
                    System.out.println("\t*** Go Promos ***");
                    System.out.println("[1] Go50");
                    System.out.println("[2] Go90");
                    System.out.println("[3] Go120");
                    System.out.print("Enter a choice: ");
                    intChoicePromo = scanner.nextInt();

                } while (intChoicePromo < 1 || intChoicePromo > 3);

                switch (intChoicePromo) {
                    case 1:
                        strPromoSelected = "*** Go50 Promos ***";
                        strPromoDetails = "-> Get 50 GB for all sites + 50GB";
                        break;
                    case 2:
                        strPromoSelected = "*** Go90 Promos ***";
                        strPromoDetails = "-> Get 90 GB for all sites + 90GB";
                        break;
                    case 3:
                        strPromoSelected = "*** Go120 Promos ***";
                        strPromoDetails = "-> Get 120 GB for all sites + 120GB";
                        break;
                }

            } else if (intChoice == 3) { // GoEXTRA

                do {
                    System.out.println();
                    strPromoSelected = "*** GoEXTRA Promos ***";
                    System.out.println("\t*** GoEXTRA Promos ***");
                    System.out.println("[1] GoEXTRA99");
                    System.out.println("[2] GoEXTRA129");
                    System.out.println("[3] GoEXTRA149");
                    System.out.print("Enter a choice: ");
                    intChoicePromo = scanner.nextInt();

                } while (intChoicePromo < 1 || intChoicePromo > 3);

                switch (intChoicePromo) {
                    case 1:
                        strPromoSelected = "*** GoEXTRA99 Promos ***";
                        strPromoDetails = "-> Get 99 GB for all sites + 99GB";
                        break;
                    case 2:
                        strPromoSelected = "*** GoEXTRA129 Promos ***";
                        strPromoDetails = "-> Get 129 GB for all sites + 129GB";
                        break;
                    case 3:
                        strPromoSelected = "*** GoEXTRA149 Promos ***";
                        strPromoDetails = "-> Get 149 GB for all sites + 149GB";
                        break;
                }

            } else if (intChoice == 4) { // UNLI 5G

                do {
                    System.out.println();
                    strPromoSelected = "*** UNLI 5G Promos ***";
                    System.out.println("\t*** UNLI 5G Promos ***");
                    System.out.println("[1] UNLI 5G 99");
                    System.out.println("[2] UNLI 5G 149");
                    System.out.println("[3] UNLI 5G 199");
                    System.out.print("Enter a choice: ");
                    intChoicePromo = scanner.nextInt();

                } while (intChoicePromo < 1 || intChoicePromo > 3);

                switch (intChoicePromo) {
                    case 1:
                        strPromoSelected = "*** UNLI 5G 99 Promos ***";
                        strPromoDetails = "-> Get 100 GB for all sites + 100GB";
                        break;
                    case 2:
                        strPromoSelected = "*** UNLI 5G 149 Promos ***";
                        strPromoDetails = "-> Get 150 GB for all sites + 150GB";
                        break;
                    case 3:
                        strPromoSelected = "*** UNLI 5G 199 Promos ***";
                        strPromoDetails = "-> Get 200 GB for all sites + 200GB";
                        break;
                }

            } else if (intChoice == 5) { // ALLNET

                do {
                    System.out.println();
                    strPromoSelected = "*** ALLNET Promos ***";
                    System.out.println("\t*** ALLNET  Promos ***");
                    System.out.println("[1] ALLNET99");
                    System.out.println("[2] ALLNET149");
                    System.out.println("[3] ALLNET199");
                    System.out.print("Enter a choice: ");
                    intChoicePromo = scanner.nextInt();

                } while (intChoicePromo < 1 || intChoicePromo > 3);

                switch (intChoicePromo) {
                    case 1:
                        strPromoSelected = "*** ALLNET99 Promos ***";
                        strPromoDetails = "-> Get 200 GB for all sites + 200GB";
                        break;
                    case 2:
                        strPromoSelected = "*** ALLNET149 Promos ***";
                        strPromoDetails = "-> Get 250 GB for all sites + 250GB";
                        break;
                    case 3:
                        strPromoSelected = "*** ALLNET199 Promos ***";
                        strPromoDetails = "-> Get 300 GB for all sites + 300GB";
                        break;
                }

            } // Load Promo IF
             */


        } while (intChoice < 1 || intChoice > 5); // Load Registration


    } // method: promptMainMen

    static void goPlusPromo() {

        int goPlusSubChoice ;

        do {
            System.out.println();
            System.out.println("\t*** Go+ Promos ***");
            System.out.println("[1] Go+99");
            System.out.println("[2] Go+129");
            System.out.println("[3] Go+149");
            goPlusSubChoice = getInput("Enter a choice: ");

        } while (goPlusSubChoice < 1 || goPlusSubChoice > 3);

        switch (goPlusSubChoice) {
            case 1: promoDetailsMenu("Go+99",8,8);
            case 2: promoDetailsMenu("Go+129",16,16);
            case 3: promoDetailsMenu("Go+149",24,24);
        }

    } // method: goPlusPromo

    static void goPromo() {

        int goSubChoice;

        do {
            System.out.println();
            System.out.println("\t*** Go+ Promos ***");
            System.out.println("[1] Go50");
            System.out.println("[2] Go90");
            System.out.println("[3] Go120");
            goSubChoice = getInput("Enter a choice: ");

        } while (goSubChoice < 1 || goSubChoice > 3);

        switch (goSubChoice) {
            case 1: promoDetailsMenu("Go50",4,4);
            case 2: promoDetailsMenu("Go90",8,4);
            case 3: promoDetailsMenu("Go120",16,4);
        }

    } // method: goPromo

    static void goExtraPromo() {


    } // method: goExtraPromo

    static void unli5GPromo() {


    } // method: unli5GPromo

    static void allNetPromo() {

    } // method: allNetPromo

    static void promoDetailsMenu(String selectedPromo, int gb, int freeGb) {

        int intActionChoice;

        do { // Subscribe DO WHILE
            System.out.println("\n*** " + selectedPromo + " Promo ***");
            System.out.println("-> Get " + gb + " GB for all sites + " + freeGb + "GB.");
            System.out.println("\t[1] Subscribe");
            System.out.println("\t[2] Exit");
            intActionChoice = getInput("Enter a choice: ");

            if (intActionChoice == 1) {

                System.out.println("\nYou are now subscribed to " + selectedPromo);

                scanner.close();
                System.exit(0);

            } else if (intActionChoice == 2) {
                scanner.close();
                System.exit(0);
            }
        } while (intActionChoice < 1 || intActionChoice > 2);

    } // method: promoDetailsMenu

    static int getInput(String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim(); // 12x

            try {
                return Integer.parseInt(input); // NumberFormatException
            } catch (Exception e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }

    } // method: getInput

    static void clearScreen() {

        System.out.print("\033[H\033[2J");
        System.out.flush();

    } // method: clearScreen


    // End: METHODS ==========================================

} // class
