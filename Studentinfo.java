import java.util.Scanner;

/**
 * Write a description of class Studentinfo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Studentinfo
{
    public static void main(String[] args){
        Scanner scan= new  Scanner(System.in);
        System.out.println("enter your name");
        String name= scan.nextLine();
        System.out.println("enter your age");
        int age=scan.nextInt(); // for whole number
        System.out.println("enter your GPA");
        double GPA= scan.nextDouble(); //for decimal values
        System.out.println("My name is:" +name);
        System.out.println("My age is:"  +age);
        System.out.println("My GPA is:"  +GPA);
        
    }
}