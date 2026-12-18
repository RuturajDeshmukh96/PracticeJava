package Practice; // package declaration

class Watch{ // parent class Watch

    void hello1(){ // method inside Watch

        System.out.println("Hello"); // prints Hello
    }
}
// child class Overloding2 exstends Watch
public class Overloding2 extends Watch{

//    @Override
//    public void hello(){
//
//        System.out.println("Overlosding method");
//    }


    // method hello taking an int parameter b
    public void hello(int b){
        int a = 1; // local variable a
        System.out.println("Overloading method"); // prints Overloading method
    }
    public static void main(String [] args ){ // main method starts program
        Overloding2 o = new Overloding2(); // creating object o of Overloding2
        o.hello(2); // calling hello(int) on object o
        o.hello1(); // calling inherited hello1() from parent Watch
    }
}
/*
 * This program shows inheritance mixed with methods having different names and paramters.
 * Overloding2 exstends Watch, so it gets the hello1() method from Watch.
 * It also defines its own hello(int b) method inside the child class.
 * In main, object o calls both hello(2) and the parent's hello1().
 */
