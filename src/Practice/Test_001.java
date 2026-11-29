package Practice;
import java.util.HashSet;
import java.util.Set;

public class Test_001 {
    public static void main (String [] args ) {
        int number [] = {10, 20, 20, 30, 40};

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();

        for (int num : number){
            if (!seen.add(num)){
                duplicate.add(num);
            }
        }
    System.out.println("Printing Duplicate Ele" + duplicate);
    }
}
