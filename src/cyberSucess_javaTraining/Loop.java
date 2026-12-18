package cyberSucess_javaTraining; // package declaration

// class showing nested for loops with letters
public class Loop {
	// main method starts the program
	public static void main (String [] args) {
		char  letter =  'a' ; // starting character a
		
		// outer loop controls 4 rows
		for (int i = 1; i <= 4; i++) {
		
			// inner loop prints i letters in current row
			for (int j = 1 ; j <= i ; j++) {
				
				System.out.print(letter +  " "); // printing letter with space
			     	letter++; // moving to next alphabet letter
				
			}
			
			System.out.println(); // going to next line after one row finishes
		}
		System.out.println("New Task "); // heading for second pattern
		char letter1 = 'a'; // another char varible starting from a
		
		// outer loop counts down from 4 to 1 rows
		for (int i = 4 ; i >=1 ; i--) {
			
			// inner loop prints same letter i times
			for (int j = 1 ; j <= i ; j++) {
				
				System.out.print(letter1); // printing letter without newline
			
			}
			System.out.println(); // new line after row
			letter1++; // changing to next letter for next row
		}
	}

}

/*
 * This file practices nested for loops by printng alphabet patterns.
 * First nested lopp makes a growing triangle from a to j.
 * Second nested loop makes an upside down triangle where each row repeats one letter.
 * Outer loop handles rows and inner loop handles columns in each row.
 */
