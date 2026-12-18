package oops; // package for oops practice

class Car_Info { // class to hold car details
        private String name; // private car name
        private String model; // private car model
        private String Engine; // private engine type
        private int carid; // private id number

        Car_Info(String name, String model, String Engine, int carid) { // normal parameterized constructor
            this.name = name; // assigning name
            this.Engine = Engine; // assigning engine
            this.model = model; // assigning model
            this.carid = carid; // assigning carid
        }


        Car_Info(Car_Info n) { // copy constructor taking another Car_Info object
            this.carid = n.carid; // copying carid from n
            this.model = n.model; // copying model from n
            this.name = n.name; // copying name from n
            this.Engine = n.Engine; // copying Engine from n

        }
        void change ( ){ // method to modify values of current object
            this.carid = 9600; // changing id to 9600
            this.Engine="Tunnned v8"; // changing engine strng
            this.model = "M5"; // changing model
            this.name = "German Babdi "; // changing name
        }

        void show() { // method to display all car details
            System.out.println("\nName  : " + name + "\nEngine : " + Engine + "\nModel : " + model + "\nCar Id : " + carid); // printing details
        }
    }

 public class Car_Run { // main class to run the program
        public static void main(String[] args) { // main method starts here
            Car_Info r = new Car_Info("Toyota", "Supraa", "V12", 00); // creating first car object r
             Car_Info s =  new Car_Info(r); // creating second object s by copying r
            r.show(); // printing original details of r
            r.change(); // updating values inside r
            System.out.println("__________________________________________________\n__________________________________________________\n__________________________________________________\n"); // printing divider lines
            r.show(); // printing updated details of r
        }
    }

/*
 * Summary: This file is about parameterized constructors and copy constructor in Java.
 * Car_Info stores private fields for a car and has a copy constructor to copy data from another object.
 * It also has change() to update values and show() to print them cleanly.
 * In main, we create r, copy it into s, change r's details and print before and after values.
 */
