import java.util.Scanner;

/**
 * Write a description of class RickshawFare here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RickshawFare
{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter distance (in km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter time (in minutes): ");
        double time = sc.nextDouble();

        System.out.print("Is the customer local? (yes/no): ");
        String isLocal = sc.next().toLowerCase();

        System.out.print("Is it night time travel? (yes/no): ");
        String isNight = sc.next().toLowerCase();

        double ratePerKm = 25;
        double ratePerMin = 2;

        double fare = (distance * ratePerKm) + (time * ratePerMin);

        fare = isLocal.equals("yes") ? fare * 0.90 : fare;  // 10% off for locals

       
        fare = isNight.equals("yes") ? fare * 1.20 : fare;  // 20% extra at night

        System.out.println("Final Fare: Rs. " + Math.round(fare));
        
    }
}