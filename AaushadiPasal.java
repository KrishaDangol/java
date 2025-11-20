import java.util.Scanner;

/**
 * Write a description of class AaushadiPasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AaushadiPasal
{
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter required medicines with quantity as a 'Pharmacist' ");
        System.out.println("Name : ");
        String medicinename1 = scan.nextLine();
        String medicinename2 = scan.nextLine();
        System.out.println("Quantity: ");
        int quantity1 = scan.nextInt();
        int quantity2 = scan.nextInt();
        System.out.println("'As per your request You have asked for "+quantity1+" of "+medicinename1+" and "+quantity2+" of "+medicinename2+"'");
        int cost1 = 100*quantity1;
        int cost2 = 150*quantity2;
        System.out.println("The Stocks we have right now is: \n Quantity we have : 20 \n The Price per packet of tablet is:100 and 150 \n Therefore Your cost will be="+cost1+" and "+cost2+"\n You Can sell medicine in terms of price per packet of tablet for : 140 and 190");
        System.out.println("Enter The Name of Medicine required as a 'Customer' : ");
        System.out.println("Name : ");
        String medicine_name2 = scan.nextLine();
        String medicine_name = scan.nextLine();
        System.out.println("Quantity: ");
        int quantityone = scan.nextInt();
        System.out.println("'As per your request You have asked for "+quantityone+" of "+medicine_name+"'");
        int sell1 = 140*quantityone;
        System.out.println("The Stocks we have right now is:15 \n The price per packet of tablet will be : 140 \n The total cost will be :"+sell1+"");
        int remainingstock = quantity1-quantityone;
        int remainingstock2 = quantity2;
        System.out.println("The remaining stock we have is : "+remainingstock+" for paracetamol and "+remainingstock2+" for pantop");
        System.out.println("THANK YOU FOR VISITING!!!!!");
    }
}