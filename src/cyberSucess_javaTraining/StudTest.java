package cyberSucess_javaTraining;

import java.util.ArrayList;
import java.util.List;

public class StudTest {

    public static void main(String[] args) {
        List<Stud> studentList = new ArrayList<>();

        studentList.add(new Stud("Aarav Sharma", "aarav@gmail.com", 85, 20, 172, 1234567890));
        studentList.add(new Stud("Priya Patel", "priya@gmail.com", 92, 21, 160, 1122334455));
        studentList.add(new Stud("Rohan Deshmukh", "rohan@gmail.com", 78, 19, 175, 1987654321));
        studentList.add(new Stud("Sneha Joshi", "sneha@gmail.com", 88, 22, 165, 1020304050));
        studentList.add(new Stud("Vikram Kulkarni", "vikram@gmail.com", 95, 20, 180, 1543216789));

       List <Stud> s =  studentList.stream()
    		   								.filter(em -> em.getMarks()>80).
    		                                  toList();
    		   							System.out.println(s);
        }
}
