import java.util.Scanner;

public class Task01
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String firstName = "";
        String lastName = "";

        firstName = safeinput.getNonZeroLenString(in, "Enter your first name");
        lastName = safeinput.getNonZeroLenString(in, "Enter your last name");

        System.out.println("\nYour full name is: " + firstName + " " + lastName);
        in.close();
    }
}
