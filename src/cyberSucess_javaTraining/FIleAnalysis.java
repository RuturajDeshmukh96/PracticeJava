package cyberSucess_javaTraining;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class FIleAnalysis {
    public static void main (String [] args ) throws Exception {

        File dir = new File("D:\\Run");
        dir.mkdir();

        File dir1 = new File("D:\\Run//Sample.txt");
        FileWriter write = new FileWriter(dir1);
        write.write("Java Tr@ining 2026 cyber sucess : ");
        write.close();

       FileReader reader =  new FileReader(dir1);

       int ch ;
       int totalchar = 0 ;
       int uppercase =  0 ;
       int lowercase = 0 ;
       int diigts = 0;
       int specialchar =  0 ;

       while((ch = reader.read()) != -1 ){
          char c  = (char ) ch ;
          totalchar++;

          if (Character.isUpperCase(c)){
              uppercase++;
          }else  if (Character.isLowerCase(c)){
              lowercase++;
          }else if (Character.isDigit(c)){
              diigts++;
           }else if (Character.isWhitespace(c)){
              specialchar++;
          }

        }
     reader.close();

       FileWriter writer = new FileWriter("D:\\Run//Sample.txt",true);
       writer.write("UpperCase :  "+ uppercase+"\n");
       writer.write("Lowercase : "+ lowercase+"\n");
       writer.write("Digits : " + diigts+"\n");
       writer.write("Special Char : " + specialchar+"\n");
       writer.close();
        System.out.println("This is the report of file Analysis : ");






    }
}
