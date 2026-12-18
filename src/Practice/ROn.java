package Practice; // Practice package

public class ROn { // class ROn representing a team

        String teamName; // strng field to hold team name
        int score; // integer field to hold team score

        // Standard Constructor (Builds the original team)
        public ROn(String name, int score) { // constructor taking name and score as paramter
            this.teamName = name; // assigning name to current object field
            this.score = score; // assigning score to current object field
        }

        // COPY CONSTRUCTOR (Your turn to write this!)
        public ROn(ROn oldTeam) { // copy constuctor taking another ROn object

                   this .teamName = "Don"; // setting hardcoded name for cloned team

                        this . score = 100; // setting hardcoded score for cloned team
        }
        public void show (){ // method to print team details
            System.out.println(teamName+ score); // prints teamName joined with score
        }
        public static void main (String [] arg ){ // main method starts program
             ROn r1 = new ROn("babu bhai", 90); // creating original object r1 using standard constructor
            ROn r2 = new ROn(r1); // creating r2 using copy constructor
            System.out.println("original"); // label for first object
            r1.show(); // calling show on r1
            System.out.println("clone"); // label for second object
           r2.show(); // calling show on r2
        }
    }

/*
 * This file practices constructors, including a copy constructor that takes another object.
 * The first constructor sets teamName and score from arguments passed during creation.
 * The second constructor accepts an ROn object and sets custom values on the new copy.
 * In main, both r1 and r2 are created and printed with show() to compare them.
 */




