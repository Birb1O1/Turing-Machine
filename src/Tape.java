import java.util.ArrayList;
import java.util.Arrays;


public class Tape
{
    private ArrayList<String> tp = new ArrayList<String>();
    private int head = 0;

    public Tape (ArrayList<String> input)
    {
        this.tp = input;
    }

    public Tape (String input)
    {
        this.tp = new ArrayList<String>(Arrays.asList(input.split("")));

        if (tp.contains(""))
        {
            tp.set(0, "_");
        }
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

    public int TgetHead()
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