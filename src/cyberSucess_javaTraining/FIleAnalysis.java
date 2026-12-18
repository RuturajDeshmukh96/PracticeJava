package cyberSucess_javaTraining; // package name
// importing file handling classes
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
// class to write text to a file and count character types
public class FIleAnalysis {
    // main method throws Exception for file errors
    public static void main (String [] args ) throws Exception {

        // making a folder object at D:\Run
        File dir = new File("D:\\Run");
        dir.mkdir(); // creating the folder if it doesnt exist

        // creating file object for Sample.txt
        File dir1 = new File("D:\\Run//Sample.txt");
        FileWriter write = new FileWriter(dir1); // opening file to write text
        write.write("Java Tr@ining 2026 cyber sucess : "); // writing sample line
        write.close(); // closing writer so data gets saved

       // opening file again to read charcters one by one
       FileReader reader =  new FileReader(dir1);

       // counters to store each character type
       int ch ;
       int totalchar = 0 ;
       int uppercase =  0 ;
       int lowercase = 0 ;
       int diigts = 0;
       int specialchar =  0 ;

       // lopp runs till reader.read() returns -1 (end of file)
       while((ch = reader.read()) != -1 ){
          char c  = (char ) ch ; // changing int code to char
          totalchar++; // adding 1 to total characters

          // checking what kind of character c is
          if (Character.isUpperCase(c)){
              uppercase++; // count capital letters
          }else  if (Character.isLowerCase(c)){
              lowercase++; // count small letters
          }else if (Character.isDigit(c)){
              diigts++; // count numbers
           }else if (Character.isWhitespace(c)){
              specialchar++; // count spaces here
          }

        }
     reader.close(); // closing reader after reading done

       // opening same file in append mode (true) to add report at end
       FileWriter writer = new FileWriter("D:\\Run//Sample.txt",true);
       writer.write("UpperCase :  "+ uppercase+"\n"); // writing uppercase count
       writer.write("Lowercase : "+ lowercase+"\n"); // writing lowercase count
       writer.write("Digits : " + diigts+"\n"); // writing digits count
       writer.write("Special Char : " + specialchar+"\n"); // writing special char count
       writer.close(); // closing file writer
        System.out.println("This is the report of file Analysis : "); // printing final message






    }
}

/*
 * This file shows how to create, write, and read files in java.
 * First it writes a text line into Sample.txt using FileWriter.
 * Then FileReader reads every character and counts uppercase, lowercase, digits, etc.
 * Finally it appends those counts back into the same file.
 */
