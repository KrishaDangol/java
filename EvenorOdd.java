import java.util.Scanner;

/**
 * Write a description of class EvenorOdd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class EvenorOdd
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        System.out.println("enter your number");
        int number=scan.nextInt();
    
       if(number%2 ==0){
           System.out.println("the number is even");
       }
       else{
           System.out.println("the system is odd");
       }
}
}