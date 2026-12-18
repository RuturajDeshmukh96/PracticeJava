package Practice; // package declaration

 // custum class Info holding two fields
 class Info {

        int id ; // integer field to store id
        String name ; // string field to store name
    }
    class CustomClass { // class with main method
    public static void main (String [] args ){ // program starts here
System.out.println("this is our custom class"); // prints intro text

      Info rutu =new Info(); // creating an Info object named rutu
      rutu.id= 33; // setting id varible of rutu object
      rutu.name  ="ruturaj "; // setting name varible of rutu object
      System.out.println(rutu.id); // printing rutu's id
  System.out.println(rutu.name); // printing rutu's name

    }


}
/*
 * This file shows how to make a custum class and use its fields in another class.
 * Class Info has two varibles: id and name.
 * Inside CustomClass main, we create an Info object called rutu using new Info().
 * Then we put values into rutu.id and rutu.name and print both on the screen.
 */
