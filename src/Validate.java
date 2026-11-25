import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Validate 
{
    private HashMap<String, Integer> labels = new HashMap<>();
    private HashMap<String, Integer> labelLines = new HashMap<>();

    private Map<String, Integer> commands = Map.of("RIGHT", 0, "LEFT", 0, "HALT", 0, "WRITE", 1, "GOTO", 1, "IF", 3);

    private ArrayList<Instruction> ins = new ArrayList<>();

    private List<String> lines = null;
    
    private int errorLine = 0;
    private boolean valid = true;
    private String reason = "";

    public Validate(List<String> v)
    {
        this.lines = v;
    }

    public int getErrorLine()
    {
        return errorLine;
    }

    public boolean isValid() 
    {
        return valid;
    }

    public String getReason() 
    {
        return reason;
    }

    public String errorMessage()
    {
        return reason;
    }

    public void pass1()
    {
        int counter = 0;
        String label = "";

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

                if (tokens[0].endsWith(":"))
                {
                    if (!tokens[0].matches("[A-Za-z][A-Za-z0-9_]*:"))
                    {
                        errorLine = i + 1;
                        reason = "Label: '" + tokens[0] + "' in line " + getErrorLine() + " is a malformed label. (must start with a letter, then letters, digits or _)";
                        valid = false;
                        return;
                    }

                    else
                    {
                        label = tokens[0].substring(0, tokens[0].length() - 1);

                        if (labels.containsKey(label))
                        {
                            errorLine = i + 1;
                            reason = "Label: '" + tokens[0] + "' in line " + getErrorLine() + " is a duplicate of the label on line " + labelLines.get(label);
                            valid = false;
                            return;
                        }
                        else
                        {
                            if (tokens.length < 2)
                            {
                                errorLine = i + 1;
                                reason = "Label: '" + tokens[0] + "' in line " + getErrorLine() + " doesn't have any following commands or arguments.";
                                valid = false;
                                return;
                            }
                            else
                            {
                                labels.put(label, counter);
                                labelLines.put(label, i + 1);
                            }
                        }
                    }

                }

                counter++;
            }
        }
    }

    public void pass2()
    {
        String label = "";
        int cmd = 0;
        String command = "";

        for (int i = 0; i < lines.size(); i++)
        {
            String trimmed = lines.get(i).trim();
            label = "";

            if (trimmed.isEmpty())
            {
                continue;
            }
            else
            {
                String[] tokens = trimmed.split("\\s+");

                if (tokens[0].endsWith(":"))
                {
                    label = tokens[0].substring(0, tokens[0].length() - 1);
                    cmd = 1;
                    command = tokens[cmd];
                }

                else
                {
                    cmd = 0;
                    command = tokens[cmd];
                }

                if (!commands.containsKey(command))
                {

                    errorLine = i + 1;
                    valid = false;
                    reason = "Unknown command at line " + getErrorLine() + ", titled: '" + command + "'";
                    return;

                }

                if(tokens.length - cmd - 1 != commands.get(command))
                {
                    errorLine = i + 1;
                    valid = false;
                    int count = commands.get(command);
                    int result = tokens.length - cmd - 1;
                    reason = "Wrong argument count at line " + getErrorLine() + ": " + command + " needs " + count + ", found " + result; 
                    return;
                }
            }
        }
    }
}
