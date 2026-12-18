package ACCESS_MODIFIERS1; // package containing protected access modifier example

public class PROTECT { // public class holding a protected variable
    protected String name = "Ruturaj" ; // protected variable can be used in same package or child classes


}
class second { // second class in the same package
    public static void main (String [ ] arg ){ // main method to run the code
   PROTECT p = new PROTECT(); // creating objct of PROTECT class
   System.out.println(p.name ); // accessing protected variable directly because both classes are in same package
}
}

/*
 * Summary: This program checks the protected access modifier consept in Java.
 * The class PROTECT has a protected String variable called name with value "Ruturaj".
 * Another class named second in the same package creates an object of PROTECT.
 * Because they are in the same package, second can directly access and print p.name.
 */