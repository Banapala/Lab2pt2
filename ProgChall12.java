
/**
 * This program is designed to take a city of the users' choice
 * and tell them about which city they chose
 * @author Felix Ponomarenko
 * @since 9/13/2025
 * @version v1.0
 */
import java.util.Scanner;
public class ProgChall12
{
    public static void main(String [] args)
    {
        String city;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a city: ");
        city = keyboard.next();
        int stringLength = city.length();
        System.out.println("\nThe city entered has: " + stringLength + " chars");
        String upperCaseCity = city.toUpperCase();
        String lowerCaseCity = city.toLowerCase();
        System.out.println("In upper case: " + upperCaseCity + "\nIn lower case: " + lowerCaseCity);
        char firstChar = city.charAt(0);
        System.out.println("First character: " + firstChar);
    }
}