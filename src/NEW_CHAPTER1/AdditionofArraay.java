package NEW_CHAPTER1; // folder name where this file lives

public class AdditionofArraay { // class name for our array sum programe
    public static void main (String [] args ){ // main method where execution starts

        float[] marks = {44.0f,45.9f,89.4f,94.5f,69.9f}; // making a float array of 5 marks
        float sum = 0 ; // varible to keep adding total marks

        for (float rum : marks){ // for-each loop picks one mark at a time
            sum = sum + rum ; // adding current mark to sum
        }
            System.out.println("The sum of this array is the : " +  sum); // printing total sum

         System.out.println("the averge og this arraay is " + sum/marks.length); // diving sum by length to get average
        }
    }

/*
This program shows how to add all numbers inside a float array.
It uses a for-each loop to go through each mark and keep a running total.
After the loop finishes, it prints both the total sum and the average value.
Great basic practice for arrays and loops in java.
*/

