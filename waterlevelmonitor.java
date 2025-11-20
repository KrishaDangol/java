import java.util.Scanner;

/**
 * Write a description of class waterlevelmonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class waterlevelmonitor
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        System.out.println("enter the water level");
        
        double waterlevel= scan.nextDouble();
        String level =(waterlevel>=1000)?"WARNING: Water level has reached 1000L":"Normal";
        System.out.println(level);
    }
}