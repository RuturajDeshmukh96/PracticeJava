package NEXT_CHAPTER; // package name

public class To { // class to add up prices in an array

    public static void main(String[] args) { // main methd starts execution
        int[] prices = {5, 12, 3, 8, 2,15 }; // array storing 6 price values
        int sum = 0; // starting total at 0

        for (int i = 0; i < prices.length; i++) { // loop goes through every price index
            sum += prices[i]; // adding current price to sum (same as sum = sum + prices[i])
        }

        System.out.println("The total sum is: " + sum); // printing final sum
    }
}

/*
This short programe calculates the total sum of integers in a prices array.
It creates a sum variable set to zero before starting a for loop.
On each step, the += shortcut adds the current array item into sum.
After the loop finishes, it prints the final total sum to the screen.
*/

