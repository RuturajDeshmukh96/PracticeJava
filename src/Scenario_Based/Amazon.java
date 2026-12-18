package Scenario_Based; // package name where this file is kept
class Amazon { // creating a class named Amazon


    public void search(String Mobile_Name  ) { // method to search mobile by name
        System.out.println(" The model name, price & Ram/Rom of the mobile is  :" + Mobile_Name ); // printng mobile name details
    }
    public void search(int Mobile_price){ // same method name but takes int price (method overloading)
        System.out.println("the model price is the " + Mobile_price); // printing the mobile price
    }
    public void search(String Proceesor , long Antutu_score){ // overloaded method taking processor string and score long
        System.out.println("the processor of this model is : "+ Proceesor + "   "  + "the antutu score of this model is " +  Antutu_score); // prints processor and score together

    }
}
     class Overloading  { // another class to test the search methods
    public static void main (String [] raj){ // main method where programe starts running

        Amazon search = new Amazon(); // making object of Amazon class

        search.search("Nothing4A-8/128"); // calling search with mobile name string
        search.search(40000); // calling search with integer price
        search.search("Snapdragon ",1000000L); // calling search with processor and long score


    }

}

/*
 * Summary: This file covers the consept of method overloading in Java.
 * The Amazon class has three search methods with the same name
 * but different paramters (name, price, or processor and score).
 * In main, we create an object and call each search method based on input type.
 */