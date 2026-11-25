
public class Instruction 
{
    // Fields
    private int line = 0;
    private String label = "";
    private String command = "";
    private String arg1 = "";
    private String arg2 = "";

    public Instruction(int l, String lab, String comm, String ag1, String ag2)
    {
        this.line = l;
        this.label = lab;
        this.command = comm;
        this.arg1 = ag1;
        this.arg2 = ag2;
    }
    
    public int IgetLine()
    {
        return line;
    }

    public String IgetLabel()
    {
        return label;
    }

    public String IgetCommand()
    {
        return command;
    }

    public String IgetArg1()
    {
        return arg1;
    }

    public String IgetArg2()
    {
        return arg2;
    }
}
