package oops; // oops package

public class CC1 { // class for car copy constructor
    private String model; // private model field
    private String engiene ; // private engine field
    private String  colour ; // private colour field
    public CC1 (String model , String engine , String  colour   ){ // parameterized constructor
        this.model = model ; // setting model
        this.engiene = engine; // setting engiene
        this.colour=  colour; // setting colour
    }
    public  CC1 (CC1 Newones ){ // copy constructor copying fields from another CC1 object
        this.model = Newones .model ; // copying model
                this.engiene= Newones .engiene ; // copying engiene
                        this.colour= Newones.colour ; // copying colour
        }
        public  void show (){ // method to display car info
        System.out.println ( "model no is : " + model + " the engine is : " + engiene + " colour  is a : "+ colour); // printing all fields
        }
        public void chage (){ // method to change car colour to black
        colour = colour = " Black  " ; // setting colour to Black
        }
    }
class Run01 { // class with main method
    public  static void main(String [] args ){ // execution starts here
        CC1 r1  = new  CC1("Supraa","turbo v6 ","Red"); // creating r1 object
        CC1 r2 = new CC1  (r1); // making r2 by copying r1
        System.out.println("start "); // printing start message
       // r1.show();
        r2.show(); // showing copied object r2
        System.out.println("change"); // printing change label
        r1.chage(); // calling chage method on r1
        r1.show(); // showing updated r1
        System.out.println("Final"); // printing final label
        r1.show(); // showing r1 again
       // r2.show();
    }
}

/*
 * Summary: Another practice file on copy constructor with private fields in class CC1.
 * CC1 takes model, engine and colour in its constructor and also has a copy constructor.
 * In Run01 main method, we create r1, copy it to r2, display r2, then change r1's colour.
 * Even after changing r1, r2 stays separate (though its second show statment is commented out).
 */