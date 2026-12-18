package Scenario_Based; // package folder name

class Me2 { // class Me2 with Zomato order methods

    public void ZomatoOrder(String dish ) { // method taking dish name as string
        System.out.println("The order is placed " + dish); // prints which dish is ordered
    }

    public  void ZomatoOrder (int quantity){ // overloaded method taking plate count as int
        System.out.println("the plates you choose"+ quantity); // prints number of plates
    }
}
class NEW4 { // class holding main method
    public static void main(String[] raj) { // program execution starts from here

        Me2 p1= new Me2(); // creating objct p1 of Me2 class

        p1.ZomatoOrder(1); // calling method with int argument
        p1.ZomatoOrder("biryani"); // calling method with string argument



    }
}

/*
 * Summary: This file is a simple example of method overloading in Java.
 * Class Me2 has two ZomatoOrder methods, one accepts int quantity
 * and another accepts a String dish name.
 * Java picks the right methd automatically based on the value passed.
 */