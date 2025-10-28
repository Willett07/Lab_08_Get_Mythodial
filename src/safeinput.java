import java.util.Scanner;
import java.util.regex.Pattern;

class safeinput
{
    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while(retString.length() == 0);

        return retString;
    }

    /**
     *
     * @param pipe Scanner opened to read from System.in
     * @param prompt prompt to display
     * @return an integer (any int)
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int ret = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextInt())
            {
                ret = pipe.nextInt();
                valid = true;
            }
            else
            {
                String trash = pipe.nextLine(); // consume invalid token
                System.out.println("Invalid integer: \"" + trash + "\"");
            }
            pipe.nextLine(); // clear newline after token (newline fix)
        } while(!valid);

        return ret;
    }

    /**
     *
     * @param pipe Scanner opened to read from System.in
     * @param prompt prompt to display
     * @return a double value
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double ret = 0.0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextDouble())
            {
                ret = pipe.nextDouble();
                valid = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("Invalid double: \"" + trash + "\"");
            }
            pipe.nextLine(); // clear newline
        } while(!valid);

        return ret;
    }

    /**
     *
     * @param pipe Scanner
     * @param prompt prompt to display (we append [low - high])
     * @param low inclusive low
     * @param high inclusive high
     * @return an int within [low, high]
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int ret = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextInt())
            {
                ret = pipe.nextInt();
                if(ret >= low && ret <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Value not in range [" + low + " - " + high + "].");
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("Invalid integer: \"" + trash + "\"");
            }
            pipe.nextLine(); // clear newline
        } while(!valid);

        return ret;
    }

    /**
     *
     * @param pipe Scanner
     * @param prompt prompt to display (we append [low - high])
     * @param low inclusive low
     * @param high inclusive high
     * @return a double within [low, high]
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double ret = 0.0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextDouble())
            {
                ret = pipe.nextDouble();
                if(ret >= low && ret <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Value not in range [" + low + " - " + high + "].");
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("Invalid double: \"" + trash + "\"");
            }
            pipe.nextLine(); // clear newline
        } while(!valid);

        return ret;
    }

    /**
     *
     * @param pipe Scanner
     * @param prompt prompt to display
     * @return true for yes (y/Y), false for no (n/N)
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String input = "";
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine().trim();
            if(input.equalsIgnoreCase("Y"))
            {
                return true;
            }
            else if(input.equalsIgnoreCase("N"))
            {
                return false;
            }
            else
            {
                System.out.println("Please enter Y or N.");
            }
        } while(!valid);

        // unreachable but required by compiler
        return false;
    }

    /**
     *
     * @param pipe Scanner
     * @param prompt prompt to display
     * @param regEx Java regex string
     * @return string matching regex (full match)
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String ret = "";
        Pattern p = Pattern.compile(regEx);
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            ret = pipe.nextLine();
            if(p.matcher(ret).matches())
            {
                valid = true;
            }
            else
            {
                System.out.println("Input does not match required pattern.");
            }
        } while(!valid);

        return ret;
    }

    /**
     * print a 60-character-wide pretty header with msg centered on the second line and 3 stars on both ends
     * public static void prettyHeader(String msg)
     *
     * @param msg message to center
     */
    public static void prettyHeader(String msg)
    {
        final int WIDTH = 60;
        // top line
        for(int i = 0; i < WIDTH; i++) System.out.print('*');
        System.out.println();

        // middle line: 3 stars, space padding, msg centered, 3 stars
        int innerWidth = WIDTH - 6; // remove 3 stars left and 3 right
        int msgLen = msg.length();
        int leftPad = (innerWidth - msgLen) / 2;
        int rightPad = innerWidth - msgLen - leftPad;

        // left 3 stars
        System.out.print("***");
        // left spaces
        for(int i = 0; i < leftPad; i++) System.out.print(' ');
        // message
        System.out.print(msg);
        // right spaces
        for(int i = 0; i < rightPad; i++) System.out.print(' ');
        // right 3 stars
        System.out.print("***");
        System.out.println();

        // bottom line
        for(int i = 0; i < WIDTH; i++) System.out.print('*');
        System.out.println();
    }
}
