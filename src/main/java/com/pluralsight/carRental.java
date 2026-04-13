package com.pluralsight;

import java.util.Scanner;

public class carRental {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter your pick up day: ");
        String pickUpDate = myScanner.nextLine();

        System.out.print("How many days are you renting for: ");
        int dayCount = myScanner.nextInt();


        System.out.print("Would you like a electronic toll tag? Yes or No");
        String tollTag = myScanner.next();


        System.out.print("Would you like a GPA? Yes or No");
        String Gpa = myScanner.next();

        System.out.print("Would you like roadside assistance? Yes or No");
        String roadSide = myScanner.next();


        System.out.print("What is your current age? ");
        int age = myScanner.nextInt();

        double dayCost  = 29.99;
        double totalCost = dayCost * dayCount;
        if (tollTag.equalsIgnoreCase("yes")) {
            totalCost +=  dayCount * 3.95;
        }
        if (Gpa.equalsIgnoreCase("yes")) {
            totalCost += 2.95;
        }
        if( roadSide.equalsIgnoreCase("yes")) {
            totalCost += 3.95;
        }
        if ( age < 25) {
            totalCost *= 1.3;
        }
        System.out.println("Your total is, " + totalCost);

    }
}
