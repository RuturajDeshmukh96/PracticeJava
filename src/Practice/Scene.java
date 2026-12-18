package Practice; // package declaration
import java.util.*; // importing java.util package for Scanner
public class Scene { // class Scene
    public static void main (String [] args  ){ // main method starts program

        System.out.println("Check your seat number Here "); // asking user to check seat
        Scanner scan = new Scanner(System.in); // making Scanner object for user input
          int Seatno = scan.nextInt(); // reading integer seat numbr from user

          if ( Seatno % 2 == 0){ // checking if seat number is even using modulo 2
              System.out.println(" Your seat is at Right side --> Enjoy your film "); // prints for even seats


        }else {System.out.println("your seat is at left side --> Enjoy your film  ");} // else statment prints for odd seats

    }
}

/*
 * This program decides if a movie seat is on the right or left side.
 * It takes a seat number from the user using Scanner and nextInt().
 * Then an if-else check uses % 2 == 0 to see if the number is even or odd.
 * Even seats print Right side and odd seats print left side.
 */