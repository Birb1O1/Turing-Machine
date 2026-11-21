import java.util.ArrayList;
import java.util.Arrays;


/*
101 - Should output [1, 0, 1]
1,0,1 - Should output [1, 0, 1]
1, 0, 1 - Should output [1, 0, 1]
1 1 - Should output [1, B, 1]
Empty - Should output [B] 
*/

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

        if (tp.isEmpty())
        {
            tp.add("B");
        }
        else
        {
            for (int i = 0; i < tp.size(); i++)
            {
                String temp = tp.get(i);
                if (temp == "")
                {
                    tp.set(i, "B");
                }
                System.out.println(temp);
            }
        }
    }

    public void printInput()
    {
        System.out.println(tp);
    }
}