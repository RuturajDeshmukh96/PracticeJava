package cyberSucess_javaTraining; // package name
// importing FileWriter for writing files and Scanner for keyboard input
import java.io.FileWriter;
import java. util. Scanner ;


// class that takes user input and saves it to a file
public class UserInput {
    // main method throws Exception for file writing errors
    public static void main(String[] args) throws Exception {

        // making Scanner object to read from keyboard
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Inforamtion : "); // asking user to type text
        String str = sc.nextLine(); // reading whole line typed by user

        // opening FileWriter for info.txt
        FileWriter w = new FileWriter("D:\\data\\info.txt");

        w.write(str); // writing user strng into the file

        w.close(); // closing writer so text gets saved

        System.out.println("File written..."); // confirming file is saved
    }
}

/*
 * This programe takes a line of text from the user and saves it in a file.
 * Scanner reads the input string from the keyboard using nextLine().
 * FileWriter opens D:\data\info.txt and writes that string inside it.
 * Closing the writer makes sure the data is properly stored on disk.
 */