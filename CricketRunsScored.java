//ST10491642 Daniel Button PROG6112 Question 2
package com.mycompany.cricketrunsscored;

public class CricketRunsScored extends Cricket {
    public CricketRunsScored(String batsmanName, String stadiumName, int totalRuns) {
        super(batsmanName, stadiumName, totalRuns);
    }

    public void printReport() {
        System.out.println("Batsman: " + getBatsman());
        System.out.println("Stadium: " + getStadium());
        System.out.println("Total Runs Scored: " + getRunsScored());
    }
}