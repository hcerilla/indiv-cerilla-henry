package com.joysistvi.s06.activity; // package

import java.util.Scanner;

public class LoadRegistrationSimulator_Activity { // class

    public static void main(String[] args) { // main method

        Scanner scanner = new Scanner(System.in);

        String strUSSDCode;
        String strPromoSelected = "";
        String strPromoDetails = "";

        int intChoice, intChoicePromo, intChoiceSub;

        do { // outer DO WHILE
            System.out.println();
            System.out.println("Dial *143# to access Globe Services");
            System.out.print("Enter USSD Code: ");
            strUSSDCode = scanner.nextLine();

            if (strUSSDCode.equals("*143#")) { // correct Code

                do { // Load Registration
                    System.out.println();
                    System.out.println("\t* Load Registration *");
                    System.out.println("[1] Go+");
                    System.out.println("[2] Go");
                    System.out.println("[3] GoExtra");
                    System.out.println("[4] UNLI 5G");
                    System.out.println("[5] ALLNET");
                    System.out.print("Enter a choice: ");
                    intChoice = scanner.nextInt();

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
                            strPromoSelected = "*** ALLNET  Promos ***";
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

                } while (intChoice < 1 || intChoice > 5); // Load Registration

            } // correct Code

            do { // Subscribe DO WHILE
                System.out.println();
                String tempStr = strPromoSelected.replace("s", "");
                System.out.println("\t\t" + tempStr);
                System.out.println(strPromoDetails);
                System.out.println("\t[1] Subscribe");
                System.out.println("\t[2] Exit");
                System.out.print("Enter a choice: ");
                intChoiceSub = scanner.nextInt();

                if (intChoiceSub == 1) {

                    System.out.println();
                    tempStr = strPromoSelected.replace(" Promos ***", "");
                    tempStr = tempStr.replace("*** ", "");
                    System.out.println("You are now subscribed to " + tempStr);

                    scanner.close();
                    return;
                } else if (intChoiceSub == 2) {
                    scanner.close();
                    return;
                }

            } while (intChoiceSub < 1 || intChoiceSub > 2); // Subscribe DO WHILE

        } while(strUSSDCode != "*143#"); // outer DO WHILE
        
    } // main method

} // class
