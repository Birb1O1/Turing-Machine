import java.util.ArrayList;
import java.util.HashMap;

public class Line 
{
    // Fields

    ArrayList<Instruction> cards = new ArrayList<>();
    HashMap<String, Integer> labels = new HashMap<>();

    Tape tape = new Tape(null);
    
    int pc = 0;
    int steps = 0;

    String status = "";

    public Line(ArrayList<Instruction> ins, HashMap<String,Integer> lab, Tape tp)
    {
        this.cards = ins;
        this.labels = lab;
        this.tape = tp;
    }
}
