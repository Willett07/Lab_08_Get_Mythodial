import java.util.Scanner;

public class Task02
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your first favorite number: ");
        int favNum1 = in.nextInt();

        System.out.print("Enter your second favorite number: ");
        int favNum2 = in.nextInt();

        System.out.println("\nYour favorite numbers are: " + favNum1 + " and " + favNum2);

        in.close();
    }
}
