import java.util.ArrayList;
import java.util.Arrays;



public class App 
{
    static boolean hasWhiteSpace(String s)
    { 
        boolean whiteSpaceDetected = false;

        for (int i = 0; i < s.length(); i++)
        {
            if(Character.isWhitespace(s.charAt(i)) ==  true)
            {
                System.out.println("WHITESPACE");
                whiteSpaceDetected = true;
            }
        }

        if (whiteSpaceDetected == true)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public static void main(String[] args) throws Exception 
    {
        System.out.println("Turing Machine Simulator!");

        System.out.println("Please enter the path to the input file:");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String inputTxt = scanner.nextLine();
        

        // Enter the input for the tape here.
        System.out.println("Please enter the tape you would like to use:");
        String inputTape = scanner.nextLine();

        while(hasWhiteSpace(inputTape) == true)
        {
            System.out.println("Rejected: Whitespace detected, please try again.");
            inputTape = scanner.nextLine();
        }

        ArrayList<String> tapeInput = new ArrayList<String>(Arrays.asList(inputTape.split("")));

        if (tapeInput.contains(""))
        {
            tapeInput.set(0, "_");
        }
        
        Tape tp = new Tape(tapeInput); 


        //Initial Turing Machine Code
        tp.printInput();
        System.out.println(tp.read());
        tp.moveRight();
        System.out.println(tp.read());
        tp.moveRight();
        System.out.println(tp.read());
        tp.moveRight();
        System.out.println(tp.read());
    }
}
