import java.util.ArrayList;

/*
Fields

cells: an ArrayList<String>, one character per cell  DONE//
head: an int, starting at 0  DONE//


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
    private int head = 0;

    public Tape (ArrayList<String> input)
    {
        this.tp = input;
    }

    public void moveLeft()
    {   
        if (head != 0)
        {
            head = head - 1;
        }
    }

    public void moveRight()
    {
        head = head + 1;

        if (head >= tp.size())
        {
            tp.add("_");
        }
    }

    public int getHead()
    {
        return head;
    }

    public String read()
    {
        return tp.get(head);
    }

    public void write(String s)
    {
        tp.set(head, s);
    }

    public void printInput()
    {
        System.out.println(tp);
    }

    public void display()
    {
        System.out.printf("%-8s", "Index:");

        for (int i = 0; i < tp.size(); i++)
        {
            System.out.printf("%-5d", i);
        }
        
        System.out.printf("%n");
        

        System.out.printf("%-8s", "Symbol:");

        for (int i = 0; i < tp.size(); i++)
        {
            System.out.printf("%-5s", tp.get(i));
        }
        
        System.out.printf("%n");
        

        System.out.printf("%-8s", "Head:");

        for (int i = 0; i < tp.size(); i++)
        {
            if(i == head)
            {
                System.out.printf("%-5s", "^");
            }
            else
            {
                System.out.printf("%-5s", " ");
            }
        }

        System.out.printf("%n");

        System.out.printf("Head is at index " + head);

        System.out.printf("%n");
        //For future purposes, print what the next command is going to be here. System.out.printf("The next command will be " + function());
    }
}