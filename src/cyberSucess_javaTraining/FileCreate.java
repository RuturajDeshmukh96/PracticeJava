package cyberSucess_javaTraining; // package name
// importing File, FileReader and FileWriter classes
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

// class to practice creating, writng, and reading a text file
public class FileCreate {
    // main method throws Exception to handle IO problems
    public static void main(String[] args) throws Exception {

        // making folder at D:\data
        File f = new File("D:\\data");
        f.mkdir(); // creates folder on disk


        // making file object for data.txt inside D:\data
        File f1 = new File("D:\\data\\data.txt");
        f1.createNewFile(); // creates empty file
        System.out.println("File cration Done : "); // prints status


        // FileWriter writes text into f1
        FileWriter f2 = new FileWriter(f1);
        f2.write("Hello Cyber Success"); // writing string to file
        f2.close(); // closing writer to save data
        System.out.println("Done : "); // prints done message


        // FileReader reads characters from f1
        FileReader r = new FileReader(f1);

        int ch = r.read(); // reading first charcter as int

        // loop runs until end of file (-1)
        while (ch != -1) {
            System.out.println((char) ch); // converting int to char and printing
            ch = r.read(); // reading next character
        }
    }
}

/*
 * This programe teaches basic file handling steps in java.
 * It makes a folder and a new text file using File class.
 * Then FileWriter writes a greeting message into that file.
 * At the end FileReader reads each letter and prints it on console.
 */