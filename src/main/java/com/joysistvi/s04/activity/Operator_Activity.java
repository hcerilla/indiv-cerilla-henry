package com.joysistvi.s04.activity; // package

public class Operator_Activity { // class

    public static void main(String[] args) { // main method

        // declaration and initialization of variables
        int intAge = 20;
        boolean blnHasValidID = true;

        boolean blnIsWeekend = false;
        boolean blnIsHoliday = true;

        int intScore = 82;

        int intNum = 45;
        int intNum2 = 78;

        // Process and Output routine
        System.out.println("==================================================");
        System.out.println("\t\tJAVA OPERATORS ACTIVITY DASHBOARD");
        System.out.println("==================================================");
        System.out.println();

        System.out.println("[1] EVENT ACCESS CHECK (Logical AND &&)");
        String strAccessStatus = (intAge >= 18 && blnHasValidID == true) ? "Allowed to enter event" : "Not allowed to enter event";
        System.out.println("Age                  : " + intAge);
        System.out.println("Has Valid ID         : " + blnHasValidID);
        System.out.println("Access Status        : " + strAccessStatus);
        System.out.println();

        System.out.println("[2] CLASS SCHEDULE CHECK (Logical OR ||)");
        String strClassStatus = (blnIsWeekend == true || blnIsHoliday == true) ? "No classes today" : "There is classes today";
        System.out.println("Is Weekend           : " + blnIsWeekend);
        System.out.println("Is Holiday           : " + blnIsHoliday);
        System.out.println("Class Status         : " + strClassStatus);
        System.out.println();

        System.out.println("[3] EXAM EVALUATION (Ternary Operator ? :)");
        String strFinalRemark = (intScore >= 75) ? "Passed" : "Failed";
        System.out.println("Student Score        : " + intScore);
        System.out.println("Final Remark         : " + strFinalRemark);
        System.out.println();


        System.out.println("[4] NUMBER COMPARISON (Ternary Operator ? :)");
        int intLargerNumber = (intNum > intNum2) ? intNum : intNum2;
        System.out.println("First Number         : " + intNum);
        System.out.println("Second Number        : " + intNum2);
        System.out.println("Larger Number        : " + intLargerNumber);
        System.out.println();

        System.out.println("==================================================");

    } // main method

} // class
