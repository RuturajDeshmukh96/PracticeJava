package DSA; // package name
import java.util.*; // importing HashMap and Scanner
// class representing student name and age
public class Hush {
    String name ; // student name
    int age ; // student age
    // constructor to set name and age
    public Hush(String name , int age ) {
        this.name = name ; // saving name
        this.age = age ; // saving age
    }
    // method to print student details
    public  void show () {
        System.out.println(" | - Name is :- " + name + " "+" | - Age is :- " +  age );
    }
}
// helper class containing main method
class Hosh {
    // main method starts execution
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in); // scanner created (unused right now)
        // HashMap mapping student roll number (Integer) to Hush objct
        HashMap <Integer,Hush> StudInfo = new HashMap<>();


        // creating 6 Hush student objects
        Hush a = new Hush("rutu",12);
         Hush a1 = new Hush("rutu1",22);
         Hush a2= new Hush("rutu2",42);
         Hush a3 = new Hush("rutu3",32);
         Hush a4 = new Hush("rutu4",52);
         Hush a5 = new Hush("rutu5",22);



         // adding each student into HashMap with roll number keys 101 to 106
         StudInfo.put(101,a);
          StudInfo.put(102,a1);
          StudInfo.put(103,a3);
          StudInfo.put(104,a4);
          StudInfo.put(105,a5);
          StudInfo.put(106,a2);


          // looping over all keys in StudInfo HashMap
          for (Integer p : StudInfo.keySet() ) {
             System.out.println(p); // printing key (roll no)

              Hush gat = StudInfo.get(p); // fetching Hush object for this key
              gat.show(); // calling show() to print student name and age

          }

    }
}

/*
 * This programe stores multiple student objects inside a HashMap.
 * Hush class keeps name and age, and has a show() methd to print them.
 * In Hosh.main we put six students into StudInfo using integer keys 101-106.
 * Then a for-each loop prints each key and its matching student details.
 */