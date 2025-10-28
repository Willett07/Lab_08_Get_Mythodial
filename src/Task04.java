import java.util.Scanner;

public class Task04
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        double total = 0.0;
        double price;

        System.out.println("Welcome to the checkout system!");
        System.out.println("Enter the price of each item, or 0 to finish.\n");

        do
        {
            System.out.print("Enter the price of your item: $");
            price = in.nextDouble();

            if (price < 0)
            {
                System.out.println("Price cannot be negative. Try again.");
            }
            else
            {
                total += price;
            }

        } while (price != 0);

        System.out.printf("\nYour total is: $%.2f\n", total);
        in.close();
    }
}
