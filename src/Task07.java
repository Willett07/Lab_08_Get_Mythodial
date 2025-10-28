public class Task07
{
    public static void main(String[] args)
    {
        // Print table header
        System.out.printf("%6s %8s\n", "C", "F");

        // Loop from -100 to 100 Celsius
        for (int c = -100; c <= 100; c++)
        {
            double f = CtoF(c);
            System.out.printf("%6d %8.2f\n", c, f);
        }
    }

    /**
     * Converts Celsius to Fahrenheit
     * @param celsius input temperature in Celsius
     * @return equivalent Fahrenheit temperature
     */
    public static double CtoF(double celsius)
    {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}
