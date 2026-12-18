package cyberSucess_javaTraining; // package name
// importing classes needed for file read/write
import javax.security.auth.callback.CallbackHandler;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

// class that creates a report file and counts letter types
public class FileReportt {
    // main method throws Exception for file operations
    public static void main(String[] args) throws Exception {

        // creating File object at the given path
        File f = new File("C:\\Users\\Admin\\IdeaProjects\\Practice\\src\\cyberSucess_javaTraining\\Report.txt");
        f.createNewFile(); // makes the file if not already there

        // opening FileWriter to write starting text
        FileWriter type = new FileWriter(f);
        type.write("Java Training Practice 2026..!" + "\n"); // writing text line
        type.close(); // closing writer

        // opening FileReader to read the file content
        FileReader reader = new FileReader(f);
        int ch; // stores ASCII code of each character
        // varibles to count each type of character
        int uppercase = 0;
        int lowercase = 0;
        int digits = 0;
        int totalchar = 0;
        int specialchar = 0;

        // loop reads characters till -1 is returned
        while ((ch = reader.read()) != -1) {
            char c = (char) ch; // casting int to char
            totalchar++; // increasing total count

            // checking character category one by one
            if (Character.isUpperCase(c)) {
                uppercase++; // add 1 to uppercase
            } else if (Character.isLowerCase(c)) {
                lowercase++; // add 1 to lowercase
            } else if (Character.isDigit(c)) {
                digits++; // add 1 to digits
            } else if (!Character.isWhitespace(c)) {
                specialchar++; // non-space symbols counted as special char
            }
        }
        // opening writer with true so old text stays and new text adds below
        FileWriter w1 = new FileWriter(f,true);
        System.out.println("lets Analyse the text : "+"\n"); // printing status message
        w1.write("UpperCase : " + uppercase + "\n"); // appending uppercase count
        w1.write("Lowercase : " + lowercase + "\n"); // appending lowercase count
        w1.write("Special char : " + specialchar + "\n"); // appending special char count
        w1.write("Digits : " + digits + "\n"); // appending digit count
       w1.close(); // closing writer
       reader.close(); // closing reader
        System.out.println("The Report is Successfully Created ☠️ "); // printing done msg
    }
}

/*
 * This file makes Report.txt, writes a line, and checks its characters.
 * FileReader reads every charcter in a while loop and checks its type.
 * It counts capital letters, small letters, digits, and special symbols.
 * Then it appends the final count summary to the same file.
 */