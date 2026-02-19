import java.util.Scanner;
/**
 * This is my third java app using Scanner methods. It will calculate tax and
 * tip for a meal.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/18/2026, (Amelia Durand, v1.0)
 * @version v1.0
 */

public class Lab2Part2Chall13
{
    public static void main(String[] args)
    {
        final double TAX_RATE = 0.0675;
        final double TIP_RATE = 0.20;

        double mealAmount;
        double tax;
        double tip;
        double total;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter meal amount: $");
        mealAmount = keyboard.nextDouble();

        tax = mealAmount * TAX_RATE;
        tip = mealAmount * TIP_RATE;
        total = mealAmount + tax + tip;

        System.out.printf("The tax is: $%,.2f\n", tax);
        System.out.printf("The tip is: $%,.2f\n", tip);
        System.out.printf("The meal cost with tax and tip is: $%,.2f\n", total);
    }
}
