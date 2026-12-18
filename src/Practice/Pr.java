package Practice; // belongs to Practice package

public class Pr { // public class Pr
    public static void main(String [] args ){ // main method starts execution


        System.out.format("%-10s %-5s\n", "नाव", "गुण"); // format prints aligned table header for strings
        System.out.format("%-10s %-5d\n", "ऋतुराज", 95); // prints name and integer score in columns
        System.out.format("%-10s %-5d\n", "भावा", 88); // prints second row using %-10s and %-5d

System.out.println(" Now print using the printf"); // normal line print with newline
        System.out.println("   "); // printing blank space line

        System.out.printf("%-10s %-5s\n", "नाव", "गुण"); // printf works same as format for table columns
        System.out.printf("%-10s %-5d\n", "Ruturaj", 95); // printng English name with marks
        System.out.printf("%-10s %-5d\n", "Rutu", 88); // printing another row with left alignment

    }
}

/*
 * This programe shows how System.out.format and System.out.printf work in Java.
 * Specifiers like %-10s and %-5d help align text and numbers into neat columns.
 * The minus sign makes the text left aligned within the given width.
 * Overall it prints two small name-and-marks tables to compare both print methods.
 */
