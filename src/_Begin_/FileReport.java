package _Begin_; // package declaration
import java.util.*; // importing utility classes
import java.io.File ; // importing File class for file creation
import java.io.FileWriter; // importing FileWriter to write text into file
import java.io.FileReader; // importing FileReader to read text from file
import java.io.IOException; // importing IOException for input/output errors

public class FileReport { // class for basic file handlng and character counting
    public static void main(String[] args) throws Exception { // main method throwing Exception for file operations


        File MyFile = new File("C:\\Users\\Admin\\IdeaProjects\\Practice\\src\\_Begin_\\Report.txt"); // pointing to Report.txt path
        MyFile.createNewFile(); // creating the file on disk if not already there

        FileWriter writer = new FileWriter(MyFile); // opening writer to put text inside MyFile
        writer.write("This is Java Training 2026..! from Cyber Success : "); // writing sample sentence into file
        writer.close(); // closing writer so text gets saved properly


        FileReader reader = new FileReader(MyFile); // opening reader to read characters from MyFile

        int ch; // varible to hold each character code read from file
        int uppercase = 0; // counter for capital letters
        int lowercase = 0; // counter for small letters
        int specialchar = 0; // counter for symbols
        int digit = 0; // counter for numbers 0-9
        int totalchar = 0; // counter for total characters read

        while ((ch = reader.read()) != -1) { // reading till end of file (-1 means no more chars)
            char c = (char) ch; // converting int code into actual char
            totalchar++; // increasing total character count


            if ((Character.isUpperCase(c))) { // checking if char is uppercase letter
                uppercase++; // add 1 to uppercase count
            } else if (Character.isLowerCase(c)) { // checking if char is lowercase letter
                lowercase++; // add 1 to lowercase count
            } else if (Character.isDigit(c)) { // checking if char is a digit
                digit++; // add 1 to digit count
            } else if (!Character.isWhitespace(c)) { // if not space/newline then it's a special symbol
                specialchar++; // add 1 to specialchar count

                FileWriter w = new FileWriter(MyFile); // creating FileWriter to overwrite file with report counts

                w.write("upper : " + uppercase + "\n"); // writing uppercase count
                w.write("lower : " + lowercase + "\n"); // writing lowercase count
                w.write("Digits : " + digit + "\n"); // writing digit count
                w.write("Special char  : " + specialchar + "\n"); // writing special char count
                w.write("Total char  : " + totalchar + "\n"); // writing total char count

                w.close(); // closing writer after writing report

            }
        }
        System.out.println("Report Done of File handling : "); // printing final confirmation message
    }

}

/*
 * Main consept: File handling with File, FileWriter, and FileReader.
 * This program creates Report.txt, writes a text line into it, and then
 * reads the file character by character to count uppercase, lowercase,
 * digits, special characters, and total characters before writing the report.
 */