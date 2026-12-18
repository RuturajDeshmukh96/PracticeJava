package CollectionFrameworks; // package name
import java.util.HashSet; // importing HashSet (stores unique items, no duplicates)
import java.util.Objects; // importing Objects helper for equals and hashCode

public class HashSett { // class HashSett with custom duplicate checking
    String name ; // instance varible for storing name
    public HashSett (String  name ){ // constructor to set name
        this.name =  name ; // assigning name paramter
    }

    @Override // overriding equals() so HashSet knows when two objects are same
    public boolean equals(Object o) { // checking if another object equals this one
        if (o == null || getClass() != o.getClass()) return false; // false if null or different class
        HashSett hashSett = (HashSett) o; // typecasting o to HashSett
        return Objects.equals(name, hashSett.name); // true if both names match
    }

    @Override // overriding hashCode() to match equals() logic
    public int hashCode() { // generating hash code based on name
        return Objects.hashCode(name); // returning hash code of name string
    }

    public static void main (String [] args ){ // main method starts here

        HashSet<HashSett> done = new HashSet<>(); // creating HashSet for HashSett objects
        HashSett j = new HashSett("Ruturaj "); // creating first object
     HashSett j1 = new HashSett(" ganesh"); // creating second object
     HashSett j2 = new HashSett(" digvijay "); // creating third object
     HashSett j3 = new HashSett("om"); // creating fourth object with "om"
     HashSett j4 = new HashSett("om"); // creating fifth object also with "om" (duplicate)

     done.add(j); // adding j to HashSet
     done.add(j1); // adding j1 to HashSet
     done.add(j2); // adding j2 to HashSet
     done.add(j3); // adding j3 to HashSet
     done.add(j4); // adding j4 (gets ignored becuase equals & hashCode match j3)

     for (HashSett  pro : done ){ // looping over unique elements in done
         System.out.println(pro.name); // printing each unique name
     }


    }}

/*
 * Main concept: Using HashSet with equals() and hashCode() to avoid duplicates.
 * This class overrides equals() and hashCode() based on the name field so that
 * two HashSett objects with the same name ("om") are treated as duplicates.
 * Adding both to the HashSet keeps only one copy when printed.
 */
