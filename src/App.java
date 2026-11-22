import java.util.ArrayList;
import java.util.Arrays;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class App 
{
    static boolean hasWhiteSpace(String s)
    { 
        boolean whiteSpaceDetected = false;

        for (int i = 0; i < s.length(); i++)
        {
            if(Character.isWhitespace(s.charAt(i)) ==  true)
            {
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

    static boolean isNotAFile (File f)
    {
        if (f.exists() && f.isFile())
        {
            return false;
        }
        else
        {
            return true;
        }
    }

    public static void main(String[] args) throws Exception 
    {
        System.out.println("Turing Machine Simulator!");

        System.out.println("Please enter the path to the input file:");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String inputTxt = scanner.nextLine();
        
        File f = new File(inputTxt);

        while(isNotAFile(f) == true)
        {
            System.out.println("The file that you entered does not exist or may be a folder. Please try again.");
            inputTxt = scanner.nextLine();
            f = new File(inputTxt);
        }

        List<String> lines = Files.readAllLines(Path.of(inputTxt));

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
        tp.display();



        scanner.close();
    }
}
