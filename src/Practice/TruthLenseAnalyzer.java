package Practice; // Practice package declaration

public class TruthLenseAnalyzer { // class representing a video deepfake analyzer

    static double alertThreshold = 19.0 ; // static varible shared by all analyzer objects
    static String leadAnalyst = "Ruturaj"; // static string holding lead analyst name
    String videoId; // instance variable for each video's id
    double fakeProbability; // instance variable for each video's fake score
    TruthLenseAnalyzer ( String videoId , double fakeProbability ){ // constructor to set video id and probability
        this.videoId = videoId; // assigning parameter videoId to object field
       // this. alertThreshold =  alertThreshold ;
        this. fakeProbability =  fakeProbability; // assigning parameter fakeProbability to object field
    }
    public void checkStatus () { // method to check if fake score crosses threshold
        if (fakeProbability > alertThreshold){ // compairing video score against static threshold
            System.out.println("  ALERT: Deepfake detected in " + videoId + " - Notify " + leadAnalyst); // prints alert with id and analyst
        }else { // runs if score is not above threshold
            System.out.println(" Checking the video Deeeply"); // prints normal checking message
        }
    }
    public static  void main (String[] args){ // main method starts program
        TruthLenseAnalyzer t1 = new TruthLenseAnalyzer("001",90.0); // creating first video object t1
        t1.checkStatus(); // checking status for video 001
        TruthLenseAnalyzer t2 = new TruthLenseAnalyzer("002",95.0); // creating second video object t2
        t2. checkStatus(); // checking status for video 002

        double[] dailyScores = {45.5, 88.0, 92.5, 30.0, 19.1, 75.0}; // array of daily fake scores
        double maxScore = dailyScores [0]; // starting maxScore with first element in array

        for (int i = 1 ; i < dailyScores.length;i++) { // looping from index 1 to end of dailyScores
            if (dailyScores[i]> maxScore){ // checking if current score is bigger than maxScore
                maxScore =  dailyScores [i]; // updating maxScore with higher value
            }
        }
        System.out.println("The highest fake probability score today was: " + maxScore); // prints highest score found
    }
}

/*
 * This file combines static fields, instance fields, constructors, and array max-finding.
 * alertThreshold and leadAnalyst are static so every TruthLenseAnalyzer object shares them.
 * Two objects t1 and t2 are created and checked against the threshold using checkStatus().
 * Then a for loop scans dailyScores to find and print the highest score of the day.
 */
