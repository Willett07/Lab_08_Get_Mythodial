import java.util.Scanner;

public class devtest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        // Test getNonZeroLenString
        String name = safeinput.getNonZeroLenString(in, "Enter your name (non-empty)");
        System.out.println("You entered: \"" + name + "\"");

        // Test getInt
        int i = safeinput.getInt(in, "Enter any integer");
        System.out.println("You entered int: " + i);

        // Test getDouble
        double d = safeinput.getDouble(in, "Enter any double");
        System.out.println("You entered double: " + d);

        // Test getRangedInt
        int ri = safeinput.getRangedInt(in, "Enter an int in range", 1, 5);
        System.out.println("Ranged int: " + ri);

        // Test getRangedDouble
        double rd = safeinput.getRangedDouble(in, "Enter a double in range", 0.5, 2.5);
        System.out.println("Ranged double: " + rd);

        // Test getYNConfirm
        boolean yn = safeinput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("YN result: " + yn);

        // Test getRegExString (SSN)
        String ssn = safeinput.getRegExString(in, "Enter SSN (###-##-####)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN: " + ssn);

        // Test prettyHeader
        safeinput.prettyHeader("Message Centered Here");
        in.close();
    }
}
