package cyberSucess_javaTraining;
import java.io.FileWriter;
import java. util. Scanner ;


public class UserInput {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Inforamtion : ");
        String str = sc.nextLine();

        FileWriter w = new FileWriter("D:\\data\\info.txt");

        w.write(str);

        w.close();

        System.out.println("File written...");
    }
}