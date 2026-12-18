package ACCESS_MODIFIERS1; // package name for this access modifier practice

public class ACCESS_MODIFIERS { // public class accessible from anywhere

    private String carname; // private varible, can only be accessed inside this class

    // public setter method to give a value to private carname
    public void  setcarname(String name ) {
        this.carname = name; // assigning parameter value to current object's carname
    }

    // public getter method to read and retun the private carname
    public  String getCarname () {
        return carname; // sending back the stored carname
    }


    public static void main(String [] arg ){ // main method starts program execution
        ACCESS_MODIFIERS s = new ACCESS_MODIFIERS(); // creating object of ACCESS_MODIFIERS

        s.setcarname("Supraaa     ..."); // setting car name using setter method
        System.out.println(s.getCarname()); // getting and printing car name
    }
}

/*
 * Summary: This program shows how private variables work with public getter and setter methods.
 * The carname variable is marked private so it cannot be changed directly from outside.
 * We use setcarname() to store a value and getCarname() to read it back safely.
 * In main, an object s is created, the car name is set to "Supraaa     ...", and then printed.
 */