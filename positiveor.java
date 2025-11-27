import java.util.Scanner;

/**
 * Write a description of class positiveor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class positiveor
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        System.out.println("enter your number");
        int number=scan.nextInt();
        if(number>=0){
           System.out.println("the number is positive"); 
        }
        else if(number==0){
            System.out.println("the number is zero");
        }
        else{
            System.out.println("the number is negative");
        }
}
}