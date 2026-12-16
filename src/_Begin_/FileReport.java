package _Begin_;
import java.util.*;
import java.io.File ;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileReport {
    public static void main(String[] args) throws Exception {


        File MyFile = new File("C:\\Users\\Admin\\IdeaProjects\\Practice\\src\\_Begin_\\Report.txt");
        MyFile.createNewFile();

        FileWriter writer = new FileWriter(MyFile);
        writer.write("This is Java Training 2026..! from Cyber Success : ");
        writer.close();


        FileReader reader = new FileReader(MyFile);

        int ch;
        int uppercase = 0;
        int lowercase = 0;
        int specialchar = 0;
        int digit = 0;
        int totalchar = 0;

        while ((ch = reader.read()) != -1) {
            char c = (char) ch;
            totalchar++;


            if ((Character.isUpperCase(c))) {
                uppercase++;
            } else if (Character.isLowerCase(c)) {
                lowercase++;
            } else if (Character.isDigit(c)) {
                digit++;
            } else if (!Character.isWhitespace(c)) {
                specialchar++;

                FileWriter w = new FileWriter(MyFile);

                w.write("upper : " + uppercase + "\n");
                w.write("lower : " + lowercase + "\n");
                w.write("Digits : " + digit + "\n");
                w.write("Special char  : " + specialchar + "\n");
                w.write("Total char  : " + totalchar + "\n");

                w.close();



            }


        }
        System.out.println("Report Done of File handling : ");
    }

}