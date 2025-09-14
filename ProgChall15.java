
/**
 * This program will take the quantity of shares and cost that a person
 * has purchased stocks for and tell them the total cost
 * @author Felix Ponomarenko
 * @since 9/13/2025
 * @version v1.0
 */
import java.util.Scanner;
public class ProgChall15
{
  public static void main(String [] args)
  {
      int sharesBought;
      double pricePerShare;
      double totalShareCost;
      double totalCost;
      final double costCommission = 0.02;
      Scanner keyboard = new Scanner(System.in);
      System.out.print("Enter number of shares purchased: ");
      sharesBought = keyboard.nextInt();
      System.out.print("Enter price of shares purchased: $");
      pricePerShare = keyboard.nextDouble();
      totalShareCost = pricePerShare * sharesBought;
      totalCost = pricePerShare + totalShareCost;
      double totalCommission = costCommission * totalShareCost;
      System.out.printf("\nTotal cost of shares are: $%.2f", totalShareCost);
      System.out.printf("\nCommission cost is: $%.2f", totalCommission);
      System.out.printf("\nTotal Cost is: $%.2f", totalCost);
  }
}