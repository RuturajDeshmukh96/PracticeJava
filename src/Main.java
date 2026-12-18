//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// short main method syntax without writing full class or public static
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    // printing a welcome statment using IO.println
    IO.println(String.format("Hello and welcome!"));

    // for lopp that runs 5 times from 1 to 5
    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        // printing the current value of i in each step
        IO.println("i = " + i);
    }
}

/*
 * Summary: This is a simple starter program using Java's short main method style.
 * First it prints a welcome message with String.format and IO.println.
 * Then a for loop counts from 1 up to 5 and prints the value of i each time.
 * It is a basic practice file for output and simple loops.
 */
