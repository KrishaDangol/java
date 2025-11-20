import java.util.Scanner;

/**
 * Write a description of class Addition here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Addition
{  public static void main(String[] args) {
        
        // Scanner class
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter first Number");
        
        int firstNum= scan.nextInt(); // for whole numbers
        System.out.println("Enter second Number");
        
        double secondNum= scan.nextDouble(); // for decimal values
        
        System.out.println("My first Number is: "+ firstNum);
        System.out.println("My second number is: "+ secondNum);
    
}
}