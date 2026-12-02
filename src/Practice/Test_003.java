package Practice;
import javax.swing.*;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
public class Test_003 {
    public static void main(String[] agr) {

        int arr[] = {12, 12, 20,20,12};

        Set<Integer> seen = new HashSet<>();
        Set<Integer> dupli = new HashSet<>();

        for (int num : arr) {
            if (!seen.add(num)) {
                dupli.add(num);
            }
        }
        System.out.println(dupli);
    }
}