package oops; // package oops

class Constructor1 { // parent class
int a ; // first integer variable
int b; // second integer variable

    public Constructor1(int a , int b){ // constructor taking two numbers

        this.a = a; // assigning parameter a to instance variable a
        this.b=b; // assigning parameter b to instance variable b
        System.out.println(a+b); // printing sum of a and b
        System.out.println(" This is the constructor example"); // printing constructor message
        }
        public void hello(){ // normal method in parent class
        System.out.println(" original hello"); // prints original hello
        }
    }
   interface Magic { // interface Magic
     void menu(); // abstract method menu
     default void maya(){ // defult method inside interface
         System.out.println("this is difault method from interface "); // printing message
         maya1(); // calling private helper method of interface

     }
     private void maya1(){ // private method only usable inside interface
         System.out.println("2nd private method from interface "); // prints private method text
     }
   }





class Two extends Constructor1 implements  Magic { // child class inheriting Constructor1 and Magic

   public Two( int a , int  b ){ // child constructor

       super(a,b); // calling parent constructor with a and b


     }

    public static void main(String[] ars) // main method where execution starts
    {

        Two obj = new Two (11,22); // creating Two object, triggers parent constructor too
      obj.hello(); // calls overridden hello method
      obj.menu(); // calls overridden menu method
      obj.maya(); // calls default method from Magic interface


      //  Constructor1 One = new Constructor1();
    //One.hello();
    }
    @Override // overriding hello method from Constructor1
    public void hello(){
        System.out.println("hello from override "); // child's message

        super.hello(); // calling parent's hello method using super keyword
        //super.
    }

    @Override // overriding abstract menu method from Magic interface

    public void menu(){
       System.out.println("oveerridden from  abstact method  "); // prints menu message

    }



}

/*
 * Summary: This programe combines constructors, super keyword, interfaces, default and private interface methods.
 * Class Two extends Constructor1 and implements Magic interface, passing a and b to parent via super().
 * It overrides hello() (and calls parent hello using super.hello()) and overrides menu().
 * Calling obj.maya() runs the interface default method which internally calls the private maya1() method.
 */