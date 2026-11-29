package Practice;
import javax.swing.*;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
public class Test_003 {
public static void main (String [ ] args ){
    int[] numbrs={12,21,12,23,23,32,32,45,45,54,56,77};

    Set<Integer> seen = new HashSet<>();
    Set<Integer> dupli = new HashSet<>();

    for (int num : numbrs){
        if (!seen.add(num)){
            dupli.add(num);
        }
    }
    System.out.println("Original Array : " + Arrays.toString(numbrs));
  //  System.out.println("Original Array : " + Arrays.toString(numbrs));
    System.out.println("Dupli Ele from Array : " + dupli);
}
}
