package Practice; // package declaration

public class Encapul1 { // class showing private data consept
    private String name ; // private string variable name
    private int age ; // private int variable age
    // constructor taking name as a paramter
    public Encapul1 (String name){
        this.name = name ; // assigning passed name to object name
        this.age = 23 ; // setting default age to 23
    }
    // method returning name
    public String setname (){
        return name ; // returns the stored name
    }


    // getter method to read private name
    public String getname() {
        return name ; // gives back name

    }

    public static void main( String [] args ) { // main method starts here

        Encapul1 p1 = new Encapul1("Ruturaj "); // creating object p1 and passing name

        System.out.println(" this is the end :  " + p1.getname()); // calling getname() and printing result

    }

}
/*
 * This program practices the basic consept of hiding data with private fields.
 * A constructor takes name as a paramter and sets age to 23.
 * Since name is private, we use getname() to read its value safely.
 * In main, an object p1 is created and its name gets printed.
 */
