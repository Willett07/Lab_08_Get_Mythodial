import java.util.Scanner;

public class Task05
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("Welcome to Reggie's Registration System!\n");

        System.out.print("Enter your student ID: ");
        String studentID = in.nextLine();

        System.out.print("Enter the course code (e.g., IT1080C): ");
        String courseCode = in.nextLine();

        System.out.print("Enter the semester (e.g., Fall 2025): ");
        String semester = in.nextLine();

        System.out.println("\nRegistration Summary:");
        System.out.println("---------------------");
        System.out.println("Student ID: " + studentID);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Semester: " + semester);

        System.out.println("\nRegistration successful! ✅");

        in.close();
    }
}
