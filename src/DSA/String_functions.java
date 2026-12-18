package DSA; // package name
import java.util.*; // importing utility package

// class to practice string joining, length(), and charAt()
public class String_functions {
 // main method where code runs
 public static void main (String [] args){
     String name = "Rohit "; // first name strng (has a space at end)
     String lname = "Sharma"; // last name string
     String fname = name + lname ; // joining both strings using +
     System.out.println(name); // printing first name
     System.out.println(lname ); // printing last name
     System.out.println(fname); // printing combined full name
     System.out.println(name + " " + lname ); // printing with extra space in between

     // loop runs for every index from 0 to length - 1
     for (int i = 0 ; i < fname.length() ;i ++){
         System.out.println(fname.charAt(i)); // printing one charcter at index i
     }
 }
}

/*
 * This file covers basic String operations in java.
 * It joins two strings together using + and prints them in different ways.
 * Then a for loop uses fname.length() to find total character count.
 * Inside the loop, charAt(i) prints each letter of the full name one by one.
 */
