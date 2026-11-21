import java.util.ArrayList;
import java.util.Arrays;


public class App 
{
    public static void main(String[] args) throws Exception 
    {
        System.out.println("Turing Machine Simulator!");

        System.out.println("Please enter the path to the input file:");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String inputTxt = scanner.nextLine();
        
        System.out.println(inputTxt);


        // Enter the input for the tape here.
        System.out.println("Please enter the tape you would like to use:");
        String inputTape = scanner.nextLine();


        ArrayList<String> tapeInput = new ArrayList<String>(Arrays.asList(inputTape.split("")));

        
        Tape tp = new Tape(tapeInput); 
        tp.printInput();
    }
}
