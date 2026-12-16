package cyberSucess_javaTraining;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FileCreate {
    public static void main(String[] args) throws Exception {

        File f = new File("D:\\data");
        f.mkdir();


        File f1 = new File("D:\\data\\data.txt");
        f1.createNewFile();
        System.out.println("File cration Done : ");


        FileWriter f2 = new FileWriter(f1);
        f2.write("Hello Cyber Success");
        f2.close();
        System.out.println("Done : ");


        FileReader r = new FileReader(f1);

        int ch = r.read();

        while (ch != -1) {
            System.out.println((char) ch);
            ch = r.read();
        }
    }
}