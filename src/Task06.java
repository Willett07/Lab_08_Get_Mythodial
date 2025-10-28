import java.util.Scanner;

public class Task06
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your header message: ");
        String msg = in.nextLine();

        prettyHeader(msg);

        in.close();
    }

    /**
     * Prints a 60-character wide header with the message centered.
     * The header has three lines: top and bottom full of asterisks,
     * and the middle line shows the centered message between triple asterisks.
     */
    public static void prettyHeader(String msg)
    {
        final int WIDTH = 60;
        int msgLength = msg.length();
        int totalPadding = WIDTH - msgLength - 6; // 3 stars on each side
        int paddingLeft = totalPadding / 2;
        int paddingRight = totalPadding - paddingLeft;

        // Top border
        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        // Middle line with message
        System.out.print("***");
        for (int i = 0; i < paddingLeft; i++)
        {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < paddingRight; i++)
        {
            System.out.print(" ");
        }
        System.out.println("***");

        // Bottom border
        for (int i = 0; i < WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}
