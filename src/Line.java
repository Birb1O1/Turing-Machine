import java.util.ArrayList;
import java.util.HashMap;

public class Line 
{
    // Fields

    private ArrayList<Instruction> cards = new ArrayList<>();
    private HashMap<String, Integer> labels = new HashMap<>();

    private Tape tape;
    
    private int pc = 0;
    private int steps = 0;

    private String status = "RUNNING";
    // Statuses are: "RUNNING", "HALTED", "ERROR", "LIMIT REACHED"


    public Line(ArrayList<Instruction> ins, HashMap<String,Integer> lab, Tape tp)
    {
        this.cards = ins;
        this.labels = lab;
        this.tape = tp;
    }

    public String getStatus()
    {
        return status;
    }

    public int getPC()
    {
        return pc;
    }

    public int getSteps()
    {
        return steps;
    }

    public String getNext()
    {
        if (pc >= cards.size())
        {
            return "Status: " + getStatus() + " | Steps: " + getSteps() + " | Next: none (ran past the last instruction without HALT).";
        }
        Instruction card = cards.get(pc);

        return "Status: " + getStatus() + " | Steps: " + getSteps() + " | Next: Line " + card.IgetLine() + " " + card.IgetCommand() + " " + card.IgetArg1() + " " + card.IgetArg2();
    }

    public void run(int limit)
    {
        while (status.equals("RUNNING") && steps < limit)
        {
            step();
        }

        if (status.equals("RUNNING"))
        {
            status = "LIMIT REACHED";
        }
    }

    public void step()
    {
        if (!status.equals("RUNNING"))
        {
            return;
        }
        else
        {
            Instruction card = cards.get(pc);

            if (card.IgetCommand().equals("LEFT"))
            {
                tape.moveLeft();
                pc = pc + 1;
            }
            else if (card.IgetCommand().equals("RIGHT"))
            {
                tape.moveRight();
                pc = pc + 1;
            }
            else if (card.IgetCommand().equals("HALT"))
            {
                status = "HALTED";
            }

            else if (card.IgetCommand().equals("WRITE"))
            {
                tape.write(card.IgetArg1());
                pc = pc + 1;
            }

            else if (card.IgetCommand().equals("GOTO"))
            {
                pc = labels.get(card.IgetArg1());
            }

            else if (card.IgetCommand().equals("IF"))
            {
                if (tape.read().equals(card.IgetArg1()))
                {
                    pc = labels.get(card.IgetArg2());
                }
                else
                {
                    pc = pc + 1;
                }
            }

            steps++;

            if (pc >= cards.size())
            {
                // Gets called if no HALT is stopping the code from checking the next line.

                status = "ERROR";
            }
        }
    }
}
