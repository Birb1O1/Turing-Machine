import java.util.ArrayList;
import java.util.Arrays;


/*
101 - Should output [1, 0, 1]
1,0,1 - Should output [1,,,0,,,1]
1, 0, 1 - Should output [1, ,, 0, ,, 1]]
1 1 - Should output [REJECTED]
Empty - Should output [_] 
*/

/*
Fields

cells: an ArrayList<String>, one character per cell
head: an int, starting at 0


Constructor (takes the raw input string)

each character becomes its own cell, using split("")
empty input gives one _ cell (watch out for the "" trap)
whitespace is rejected before Tape is built: App checks it and asks again


Methods

read(): returns the symbol in the current cell
write(s): replaces the current cell. It never inserts or shifts cells, and writing _ erases.
moveRight(): if the head would step past the end, add a _ cell first, then move
moveLeft(): move left, or stay put if already at 0
getHead(): returns the head index (the display needs it)
display: shows a row of indices, a row of cells, and a head marker under the current cell. It has to show every nonblank cell. */

public class Tape
{
    private ArrayList<String> tp = new ArrayList<String>();

    public Tape ()
    {
        System.out.println("No array list received for Tape.");
    }

    public Tape (ArrayList<String> input)
    {
        this.tp = input;

        if (tp.contains(""))
        {
            System.out.println("EXECTUED");
            tp.set(0, "_");
        }
        else if (tp.contains(" ") )
        {
            do
            {
                System.out.println("Rejected please call again");
                
            }
            while(tp.contains(" "));
        }
    }

    public void printInput()
    {
        System.out.println(tp);
    }
}