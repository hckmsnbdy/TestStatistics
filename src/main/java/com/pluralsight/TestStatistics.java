package com.pluralsight;

public class TestStatistics {
    public static void main(String[] args) {
        // List of the scores
        int[] testScores = {5,80,73,44,90,67,30,81,94,100,0,0};
        //Sum calculation of the list
        int sum = 0;
       for(int score:testScores){

            sum += score;
       }
        // Max score calculation with for loop
        int maxScore = testScores[0];
       for(int score:testScores){

           maxScore = Math.max(score,maxScore);
       }
        System.out.println("Highest score: " + maxScore);

        // Min score calculation with for loop
        int minScore = testScores[0];
        for(int score:testScores){

            minScore= Math.min(score,minScore);
        }
        System.out.println("Lowest score: " + minScore);

        //Average calculation
        int averageScore = sum/testScores.length;
        System.out.println("Average score: " + averageScore);

        //BONUS: Median value

        if(testScores.length % 2 == 0){

            int mid1 = testScores.length/2-1; //4
            int mid2 = testScores.length/2; //6
            System.out.println("Median: " + (testScores[mid1]+testScores[mid2])/2 );
        }
        else {
            System.out.println("Median: " + testScores[testScores.length/2]);

        }



    }

}
