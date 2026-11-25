import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Validate 
{
    private HashMap<String, Integer> labels = new HashMap<>();
    private ArrayList<Instruction> ins = new ArrayList<>();
    private List<String> lines = null;
    private int index = 0;
    private boolean valid = true;
    private String reason = "";

    public Validate(List<String> v)
    {
        this.lines = v;
    }

    public int getIndex()
    {
        return index;
    }

    public boolean isValid() 
    {
        return valid;
    }

    public String getReason() 
    {
        return reason;
    }

    public void pass1()
    {
        for (int i = 0; i < lines.size(); i++)
        {
            String trimmed = lines.get(i).trim();

            if (trimmed.isEmpty())
            {
                continue;
            }
            else
            {
                String [] tokens = trimmed.split("\\s+");

                for (int y = 0; y < tokens.length; y++)
                {
                    System.out.println(tokens[y]);
                }
            }
        }
    }
}
