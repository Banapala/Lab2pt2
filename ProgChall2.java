
/**
 * This program will display the first, middle, and last name
 * of the person who follows the prompt
 * @author Felix Ponomarenko
 * @since 9/13/2025
 * @version v1.0
 */
import java.util.Scanner;
public class ProgChall2
{
    public static void main(String [] args)
    {
        String firstName, middleName, lastName;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        firstName = keyboard.next();
        System.out.print("Enter your middle name: ");
        middleName = keyboard.next();
        System.out.print("Enter your last name: ");
        lastName = keyboard.next();
        char firstChar = firstName.charAt(0);
        char secondChar = middleName.charAt(0);
        char thirdChar = lastName.charAt(0);
        System.out.println("\nMy name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstChar + secondChar + thirdChar);
    }
}