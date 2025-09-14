
/**
 * This program will take the cost of your meal and calculate
 * what the tax is and what you should tip, as well as the combination
 * @author Felix Ponomarenko
 * @since 9/13/2025
 * @version v1.0
 */
import java.util.Scanner;
public class ProgChall13
{
  public static void main(String [] args)
{
    double mealCost;
    final double tax = 0.0775;
    final double tip = 0.2;
    Scanner keyboard = new Scanner(System.in); 
    System.out.print("Enter meal amount: $");
    mealCost = keyboard.nextDouble();
    double totalTax = mealCost * tax;
    double totalTip = mealCost * tip;
    double total = mealCost + totalTax + totalTip;
    System.out.printf("\nThe tax is: $%.2f", totalTax);
    System.out.printf("\nThe tip is: $%.2f", totalTip);
    System.out.printf("\nThe meal cost with tax and tip is: $%.2f", total);
    
}
}