package NEXT_CHAPTER; // package name

public class Array_reverse_print { // class with commented reverse loops and active for-each loop

//        public static void main(String[] args) {
 //   System.out.println("Printing array  ");
//            String[] Names = {"Ruturaj ", "Shahu", "Deshmukh"};
//            for (int i =2; i <Names.length; i--) {
//                System.out.println(Names[i]);
//            }
//        }
//    }


//    public static void main(String[] args) {
//        String[] Names = {"Ruturaj ", "Shahu", "Deshmukh"};
//        System.out.println("Printing array in reverse direction ");
//        for (int i =Names.length-1; i>=0; i--) {
//
//            System.out.println(Names[i]);
//        }
//    }
//}

//          public static void main (String [] arge ){
//
//              int [] marks = {55,85,95,105,};
//             System.out.println("printing the array using the for - each loop ");
//              for (int element : marks ){
//                  System.out.println(element);
//              }
//          }
//}

 public static void main (String [] args ) { // main method starts the program

     String[] Names = {"Gaanesh ", "Ruturaaaj ", "Rajesh  ", "ravindra"}; // creating String array with 4 names
     System.out.println("Printing the Array String using the for each loop "); // heading text
     for (String element : Names) { // for-each loop picks each strng one by one
         System.out.println(element); // printng the current name
     }
 }

 }

/*
This file contains a few commented-out experiments for reverse printing and arrays.
The active main method creates a String array of four names and prints them out.
It uses an enhanced for-each loop so we don't have to manage an index variable manually.
Good for comparing normal index loops (commented above) with the simpler for-each style.
*/