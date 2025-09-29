//ST10491642 Daniel Button PROG6112 Question 1
package cricketruns;

import java.util.Scanner;

public class CricketRuns {
    public static void main(String[] args) {
        // Define batsmen and stadiums
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};
        String[] stadiums = {"Wanderers", "St. George's", "Kingsmead"};

        // 2D array for runs: rows = batsmen, columns = stadiums
        int[][] runs = new int[3][3];

        // Single arrays for totals and max per stadium
        int[] batsmanTotals = new int[3];
        int[] stadiumTotals = new int[3];
        int[] maxPerStadium = new int[3];

        // Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for inputs
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Enter runs scored by " + batsmen[i] + " at " + stadiums[j] + ": ");
                runs[i][j] = scanner.nextInt();

                // Update batsman total
                batsmanTotals[i] += runs[i][j];

                // Update stadium total
                stadiumTotals[j] += runs[i][j];

                // Update max per stadium
                if (runs[i][j] > maxPerStadium[j]) {
                    maxPerStadium[j] = runs[i][j];
                }
            }
        }

        scanner.close();

        // Find stadium with most runs
        int maxStadiumRuns = 0;
        String maxStadium = "";
        for (int j = 0; j < 3; j++) {
            if (stadiumTotals[j] > maxStadiumRuns) {
                maxStadiumRuns = stadiumTotals[j];
                maxStadium = stadiums[j];
            }
        }

        // Display the report
        System.out.println("\nCricket Runs Report");
        System.out.println("");
        System.out.printf("%-15s %-15s %-15s %-15s %-10s\n", "Stadium", batsmen[0], batsmen[1], batsmen[2], "Total");
        System.out.println("");

        for (int j = 0; j < 3; j++) {
            System.out.printf("%-15s %-15d %-15d %-15d %-10d\n",
                    stadiums[j], runs[0][j], runs[1][j], runs[2][j], stadiumTotals[j]);
        }

        System.out.println("");
        System.out.printf("%-15s %-15d %-15d %-15d %-10d\n",
                "Batsman Total", batsmanTotals[0], batsmanTotals[1], batsmanTotals[2],
                batsmanTotals[0] + batsmanTotals[1] + batsmanTotals[2]);
        System.out.println("");

        // Highest runs per stadium
        System.out.println("\nHighest Runs Scored Per Stadium:");
        for (int j = 0; j < 3; j++) {
            System.out.println(stadiums[j] + ": " + maxPerStadium[j]);
        }

        // Stadium with most runs
        System.out.println("\nStadium with the most runs scored: " + maxStadium + " (" + maxStadiumRuns + " runs)");
    }
}