package Practice;
import java.util.HashSet;
import java.util.Set;
public class Test_002 {
public static void main (String [] arg ){

    int number [] = {1,2,2,3,3,4,4,5,7,88,77,66};

    Set<Integer> seen = new HashSet<>();
    Set<Integer> dupli = new HashSet<>();

    for (int num : number ){
        if (!seen.add(num)){
            dupli.add(num);
        }
    }
    System.out.println(dupli);
}
}
