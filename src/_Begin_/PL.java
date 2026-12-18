package _Begin_; // package name

public class PL { // class PL for Profit and Loss calculation
    public static void main(String []args ) { // main method entry point


    int costprice = 10 ; // varible storing buying price (cost price)
    int sellprice = 5 ; // variable storing selling price
    if (costprice >= sellprice) { // checking if cost price is higher or equal to sell price
        System.out.println("loss of ---> "+ (costprice-sellprice)); // printing loss amount becuase cost >= sell
    }else { // runs when sell price is greater than cost price
        System.out.println("Profit of ---> " + (sellprice-costprice)); // printing profit amount
    }
    }
}

/*
 * Main concept: Simple if-else comparison for profit and loss.
 * This program compares costprice and sellprice variables.
 * If costprice is greater or equal, it calculates and prints the loss;
 * otherwise it prints the profit made on the item.
 */
