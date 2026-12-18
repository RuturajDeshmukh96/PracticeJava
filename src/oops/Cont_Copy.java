package oops; // grouping inside oops package

public class Cont_Copy { // class for laptop/device details
    String Devicename ; // stores device brand name
    String Model ; // stores model name
    int Modelno; // stores model number
    float Prize ; // stores price in decimal

   public Cont_Copy (String Devicename , String Model , int Modelno , float Prize ){ // main constructor with all 4 inputs
       this.Devicename = Devicename ; // saving Devicename into current object
       this.Model = Model ; // saving Model
       this.Modelno = Modelno ; // saving Modelno
       this .Prize = Prize ; // saving Prize
   }
   Cont_Copy (Cont_Copy S){ // copy constructor taking another Cont_Copy object S
       this.Devicename = S.Devicename ; // copying Devicename from S
       this.Prize = S.Prize; // copying Prize from S
       this.Model = S.Model ; // copying Model from S
       this.Modelno = S.Modelno ; // copying Modelno from S

   }
  public void show () { // methd to print all device info
      System.out.println("\nDevice name : " + Devicename + "\nModel : " + Model + "\nModel no : " + Modelno + "\nPrizee of Product : " + Prize); // printing details
  }
  public void change () { // method to change values of this object
       this.Devicename = "MacBook"; // changing device name
       this.Model = "Air"; // changing model
       this.Modelno = 1221; // changing model number
       this.Prize = 2000000f; // changing prize value
  }
}
class Done { // runner class with main
    public static void main(String[] args) { // main method where execution starts


        Cont_Copy c1 = new Cont_Copy("Acer", "AL15", 12345, 65000f); // creating c1 object
        Cont_Copy c2 = new Cont_Copy(c1); // creating c2 as a copy of c1
        c1.show(); // printing c1 before change
        c1.change(); // updating c1 values
        c1.show(); // printing c1 after change
    }
}

/*
 * Summary: This file shows how a copy constructor copies values from one objct to another.
 * Cont_Copy stores device name, model, model number and prize using normal and copy constructors.
 * In main, c1 is created first and then c2 is created by passing c1 into the copy constructor.
 * Then c1 is modified with change() and printed before and after the update.
 */