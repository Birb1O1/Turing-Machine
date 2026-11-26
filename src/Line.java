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

    public void step()
    {
        if (!status.equals("RUNNING"))
        {
            return;
        }
        else
        {
            Instruction card = cards.get(pc);

            if (card.equals("LEFT"))
            {
                tape.moveLeft();
                pc = pc + 1;
            }
            else if (card.equals("RIGHT"))
            {
                tape.moveRight();
                pc = pc + 1;
            }
            else if (card.equals("HALT"))
            {
                status = "HALTED";
                pc = pc + 1;
            }

            else if (card.equals("WRITE"))
            {
                tape.write(card.IgetArg1());
                pc = pc + 1;
            }

            else if (card.equals("GOTO"))
            {
                pc = labels.get(card.IgetArg1());
            }

            else if (card.equals("IF"))
            {
                
            }

            steps++;

            if (pc >= cards.size())
            {
                status = "ERROR";
            }
        }
    }
}
