package com.joysistvi.s09.discussion;

import java.util.Scanner;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String tmpText, tmpSearch;
        boolean blnExists;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text : ");
        String strText = scanner.nextLine();

        System.out.print("Search string : ");
        String strSearchString = scanner.nextLine();

        tmpText = strText.toUpperCase();
        tmpSearch = strSearchString.toUpperCase();

        blnExists = tmpText.contains(tmpSearch);

        if (blnExists) {
            System.out.println(strText + " contains " + strSearchString);
        } else {
            System.out.println(strText + " does not contain " + strSearchString);
        }

        scanner.close();
    }
}
