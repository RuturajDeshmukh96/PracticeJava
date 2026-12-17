package cyberSucess_javaTraining;
import javax.security.auth.callback.CallbackHandler;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileReportt {
    public static void main(String[] args) throws Exception {

        File f = new File("C:\\Users\\Admin\\IdeaProjects\\Practice\\src\\cyberSucess_javaTraining\\Report.txt");
        f.createNewFile();

        FileWriter type = new FileWriter(f);
        type.write("Java Training Practice 2026..!" + "\n");
        type.close();

        FileReader reader = new FileReader(f);
        int ch;
        int uppercase = 0;
        int lowercase = 0;
        int digits = 0;
        int totalchar = 0;
        int specialchar = 0;

        while ((ch = reader.read()) != -1) {
            char c = (char) ch;
            totalchar++;

            if (Character.isUpperCase(c)) {
                uppercase++;
            } else if (Character.isLowerCase(c)) {
                lowercase++;
            } else if (Character.isDigit(c)) {
                digits++;
            } else if (!Character.isWhitespace(c)) {
                specialchar++;
            }
        }
        FileWriter w1 = new FileWriter(f,true);
        System.out.println("lets Analyse the text : "+"\n");
        w1.write("UpperCase : " + uppercase + "\n");
        w1.write("Lowercase : " + lowercase + "\n");
        w1.write("Special char : " + specialchar + "\n");
        w1.write("Digits : " + digits + "\n");
       w1.close();
       reader.close();
        System.out.println("The Report is Successfully Created ☠️ ");
    }
}