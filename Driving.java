import java.util.Scanner;

/**
 * Write a description of class Driving here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Driving
{
    public static void main(String[] args) {
        // Ternery Operator
        //int age= 18;
        Scanner input= new Scanner(System.in);
        int age= input.nextInt();
        
        String isValid= (age >= 18)? "Driving is allowed" : "Driving is not allowed";
        System.out.println(isValid);
    }
}