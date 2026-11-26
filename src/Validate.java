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

    public HashMap<String, Integer> getLabels()
    {
        return labels;
    }

    public String getReason() 
    {
        return reason;
    }

    public String errorMessage()
    {
        return reason;
    }

    public ArrayList<Instruction> getIns() 
    {
        return ins;
    }

    public void pass1()
    {
        int counter = 0;
        String label = "";

        for (int i = 0; i < lines.size(); i++)
        {
            // Get one line at a time from this string. 
            String trimmed = lines.get(i).trim();

            if (trimmed.isEmpty())
            {
                // Blank line
                continue;
            }
            else
            {
                // Cleans the token from any spacebars and isolates each word

                String [] tokens = trimmed.split("\\s+");

                // Checks whether the first token is a label or not.
                if (tokens[0].endsWith(":"))
                {
                    // Checks if the label follows the exact format and always starts with a letter.
                    if (!tokens[0].matches("[A-Za-z][A-Za-z0-9_]*:"))
                    {
                        // Rejected
                        errorLine = i + 1;
                        reason = "Label: '" + tokens[0] + "' in line " + getErrorLine() + " is a malformed label. (must start with a letter, then letters, digits or _)";
                        valid = false;
                        return;
                    }

                    else
                    {
                        // Safe

                        //Chops off the ":" from the label for checking.
                        label = tokens[0].substring(0, tokens[0].length() - 1);

                        // Checks if the label already exists and prints out what label duplicated in which line, and where its original one is.
                        if (labels.containsKey(label))
                        {
                            // Label duplicated
                            errorLine = i + 1;
                            reason = "Label: '" + tokens[0] + "' in line " + getErrorLine() + " is a duplicate of the label on line " + labelLines.get(label);
                            valid = false;
                            return;
                        }
                        else
                        {
                            // Label is not a duplicate.

                            // Checks if the label has any following commands or arguments "scan: RIGHT" -> accepted, "scan:" -> rejected.
                            if (tokens.length < 2)
                            {
                                // Rejected

                                errorLine = i + 1;
                                reason = "Label: '" + tokens[0] + "' in line " + getErrorLine() + " doesn't have any following commands or arguments.";
                                valid = false;
                                return;
                            }
                            else
                            {
                                // Accepted, labels get stored in "labels", and what line they're on is stored in "labelLines".

                                labels.put(label, counter);
                                labelLines.put(label, i + 1);
                            }
                        }
                    }

                }

                counter++;
            }
        }

        if (counter == 0)
        {
            reason = "The program file is empty.";
            valid = false;
        }
    }



    public void pass2()
    {
        String label = "";
        int cmd = 0;
        String command = "";
        String target = "";
        String arg1 = "";
        String arg2 = "";

        for (int i = 0; i < lines.size(); i++)
        {
            String trimmed = lines.get(i).trim();
            label = "";     // Resets the label for every loop so that not all contain a label.
            arg1 = "";
            arg2 = "";

            //If true, then it means that it's a blank line. Then just continues the loop.
            if (trimmed.isEmpty())
            {
                continue;
            }
            else
            {
                String[] tokens = trimmed.split("\\s+");


                // Checks if the command is on the first token or not.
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

                // Checks if the command is an existing and real command.
                if (!commands.containsKey(command))
                {

                    errorLine = i + 1;
                    valid = false;
                    reason = "Unknown command at line " + getErrorLine() + ", titled: '" + command + "'";
                    return;

                }

                // Checks if there's a extra/lacking argument in the code line.
                if(tokens.length - cmd - 1 != commands.get(command))
                {
                    errorLine = i + 1;
                    valid = false;
                    int count = commands.get(command);
                    int result = tokens.length - cmd - 1;
                    reason = "Wrong argument count at line " + getErrorLine() + ": " + command + " needs " + count + ", found " + result; 
                    return;
                }

                // Checks if the symbols in the WRITE or IF command are only 1.
                if ((command.equals("WRITE") || command.equals("IF")) && tokens[cmd + 1].length() != 1)
                {
                    errorLine = i + 1;
                    valid = false;
                    reason = command + " needs a single-character symbol, found '" + tokens[cmd + 1] + "' at line: " + getErrorLine();
                    return;
                }

                if (command.equals("WRITE"))
                {
                    arg1 = tokens[cmd + 1];
                }

                // Checks if the IF command contains a GOTO afterwards
                if (command.equals("IF"))
                {
                    if (!tokens[cmd + 2].equals("GOTO"))
                    {
                        // Does not contain
                        errorLine = i + 1;
                        valid = false;
                        reason = "IF command must contain a GOTO, found '" + tokens[cmd + 2] + "' at line: " + getErrorLine();
                        return;
                    }
                    else
                    {
                        // Validate if the target of GOTO exists and get what line it is on.

                        target = tokens[cmd + 3];

                        if (!labels.containsKey(target))
                        {
                            errorLine = i + 1;
                            reason = "Target jump titled: '" + target + "' on line: " + getErrorLine() + " is not an existing label.";
                            valid = false;
                            return;
                        }
                        else
                        {
                            arg2 = target;
                        }
                    }

                    arg1 = tokens[cmd + 1];
                }

                if (command.equals("GOTO"))
                {
                    // Validate if the target of GOTO exists and get what line it is on.

                    target = tokens[cmd + 1];

                    if (!labels.containsKey(target))
                    {
                        errorLine = i + 1;
                        reason = "Target jump titled: '" + target + "' on line: " + getErrorLine() + " is not an existing label.";
                        valid = false;
                        return;
                    }
                    else
                    {
                        arg1 = target;
                    }
                }

                ins.add(new Instruction(i + 1, label, command, arg1, arg2));
            }
        }


    }
}
