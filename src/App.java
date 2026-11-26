import java.util.ArrayList;
import java.util.Arrays;
import java.io.File;
import java.io.IOException;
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

    static boolean isNotFile (File f)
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

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        
        boolean loaded = false;
        List<String> lines = null;

        while(!loaded)
        {
            System.out.println("Please input a '.txt' file within the folder.");
            String inputTxt = scanner.nextLine();
            File f = new File(inputTxt);
            
            if(isNotFile(f))
            {
                System.out.println("File was not found/the input could have been a folder.");

                continue;
            }

            try 
            {
                lines = Files.readAllLines(Path.of(inputTxt));
                loaded = true;
            } 
            catch (IOException e) 
            {
                System.out.println("Couldn't read this file type. Please try again.");
                continue;
            }
        }

        System.out.println(lines);
        Validate test = new Validate(lines);

        test.pass1();
        if (test.isValid() == true)
        {
            test.pass2();

            if (test.isValid() == true)
            {
                /*for(Instruction x : test.getIns())
                {
                    System.out.println(x.IgetLine() + ", " + x.IgetLabel() + ", " + x.IgetCommand() + ", " + x.IgetArg1() + ", " + x.IgetArg2());
                }*/

                // ALL TAPE INPUTS BEYOND THIS LINE

                // Enter the input for the tape here.
                System.out.println("Please enter the tape you would like to use:");
                String inputTape = scanner.nextLine();

                while(hasWhiteSpace(inputTape) == true)
                {
                    System.out.println("Rejected: Whitespace detected, please try again.");
                    inputTape = scanner.nextLine();
                }

                Tape tp = new Tape(inputTape); 

                Line machine = new Line(test.getIns(), test.getLabels(), tp);

                int limit = 0;
                boolean gotLimit = false;

                while(!gotLimit)
                {
                    System.out.println("Please enter a positive integer to set the limit of steps for the machine, or press 'ENTER' to use the default settings.");
                    String inputLimit = scanner.nextLine();

                    if (inputLimit.isEmpty())
                    {
                        limit = 10000;
                        gotLimit = true;
                    }
                    else
                    {
                        try
                        {
                            limit = Integer.parseInt(inputLimit);

                            if (limit <= 0)
                            {
                                System.out.println("Must be a positive number, please try again.");
                            }
                            else
                            {
                                gotLimit = true;
                            }
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Input was not an integer. Please try again.");
                            continue;
                        }
                    }
                }

                machine.run(limit);

                //Initial Turing Machine Code
                tp.display();

                System.out.println(machine.getStatus() + ", " + machine.getSteps());

                scanner.close();
            }
            else
            {
                System.out.println(test.errorMessage());
            }
        }
        else
        {
            System.out.println(test.errorMessage());
        }
    }
}
