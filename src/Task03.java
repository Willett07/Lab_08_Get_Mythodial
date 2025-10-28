import java.util.Scanner;

public class Task03
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your birth year (e.g., 2001): ");
        int year = in.nextInt();

        System.out.print("Enter your birth month (1–12): ");
        int month = in.nextInt();

        System.out.print("Enter your birth day (1–31): ");
        int day = in.nextInt();

        System.out.print("Enter your birth hour (0–23): ");
        int hour = in.nextInt();

        System.out.print("Enter your birth minute (0–59): ");
        int minute = in.nextInt();

        System.out.println("\nYou were born on " + month + "/" + day + "/" + year +
                " at " + String.format("%02d:%02d", hour, minute));

        in.close();
    }
}
