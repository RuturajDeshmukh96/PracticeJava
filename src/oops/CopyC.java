package oops; // package declaration

public class CopyC { // class to practice copy constructor
    private String model ; // private varible for car model
    private String engine ; // private variable for engine
    private  String company ; // private variable for company name
    public CopyC (String model , String engine  , String company ){ // parameterized constructor
        this . model = model ; // setting model
        this . engine =  engine   ; // setting engine
        this  . company =  company ; // setting company
    }
    public CopyC(CopyC New ){ // copy constructor copying data from New
        this.model = New.model; // copying model
        this.engine= New . engine ; // copying engine
        this.company = New . company ; // copying company
    }
    public void show (){ // method to print car details
        System.out.println("model of car is : " + model + "  engine is  : " +engine  + "  company  of the car is : " + company); // printing fields
    }
    public void  change (){ // method to replace fields with new values
        model= model = "Virtus"; // setting model to Virtus
        engine = engine = " turboo " ; // setting engine
         company = company  = "volkswagon "; // setting company
    }

}
class Root { // runner class
    public static void main (String [] args ){ // main method starts program
        CopyC c =  new CopyC ("supraa","  turbo v6 ","Toyota"); // creating first object c
        CopyC d = new CopyC(c); // creating copy object d from c
        System.out.println("Start "); // printing start message
        c.show(); // showing original values of c
        System.out.println("lets make changes  "); // message before update
        c.change(); // changing values inside c
        System.out.println("final "); // printing final heading
        c.show(); // showing updated c values

    }
}

/*
 * Summary: This programe practices copy constructor with private car details in CopyC.
 * CopyC takes model, engine and company in its constructor and also has a copy constructor.
 * In Root's main method, object c is created, copied into d, and then c is updated via change().
 * Finally c.show() prints the changed car values on the screen.
 */