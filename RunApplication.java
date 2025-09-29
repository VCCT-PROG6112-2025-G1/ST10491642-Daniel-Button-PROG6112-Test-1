package com.mycompany.cricketrunsscored;

import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt for cricketer's name
        System.out.print("Enter the cricketer's name: ");
        String batsmanName = scanner.nextLine();

        // Prompt for stadium name
        System.out.print("Enter stadium name: ");
        String stadiumName = scanner.nextLine();

        // Prompt for total runs with customized message
        System.out.print("Enter the total runs scored by " + batsmanName + " at " + stadiumName + ": ");
        int totalRuns;
        try {
            totalRuns = scanner.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter a valid number for total runs.");
            scanner.close();
            return;
        }

        // Instantiate CricketRunsScored
        CricketRunsScored cricket = new CricketRunsScored(batsmanName, stadiumName, totalRuns);

        // Print the report
        cricket.printReport();

        scanner.close();
    }
}