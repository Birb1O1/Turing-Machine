

public class App 
{
    public static void main(String[] args) throws Exception 
    {
        System.out.println("Turing Machine Simulator!");

        System.out.println("Please enter the path to the input file:");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String inputTxt = scanner.next();

        System.out.println(inputTxt);
    }
}
