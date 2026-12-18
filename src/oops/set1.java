package oops; // package declaration

public class set1 { // class practicing private fields with getters
    private String name ; // private name field
    private int score ; // private score field

    public set1(String name , int score) { // constructor taking name and score
        this.name =name ; // saving name
        this.score = score  ; // saving score
        System.out.println("this is the example o the encapsulaton"); // prints message from constructor
    }
  //  public void setdetails() {
        //name = "Ruturaj ";
        //score = 99;
   // }
    public  int getscore (){ // getter method to read private score
        return score ; // retun score
    }
    public String getname (){ // getter method to read private name
        return name ; // returns name strng
    }

public static void main (String [] args ){ // main method where program runs
        set1 info = new set1("rutu",0) ; // creating set1 object using constructor


    System.out.println("the name is : "+info.getname()); // printing name using getter
    System.out.println("the score is : "+info.getscore()); // printing score using getter

//    info.setdetails();
//    System.out.println("the name is :-  "+info.getname());
//    System.out.println("the score is :-  "+info.getscore());
//}
}
}

/*
 * Summary: Simple practice file for data hiding using private fields and getter methods.
 * Class set1 keeps name and score private and sets them inside its constructor.
 * getname() and getscore() allow reading those private values from outside.
 * In main, an object named info is created and both values are printed using the getters.
 */
