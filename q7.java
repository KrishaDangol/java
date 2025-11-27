import java.util.Scanner;

/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float mp,sp,discount= 0;
        char category;
         System.out.print("Enter the marked price of the item: ");
         mp = sc.nextFloat();

        
        System.out.print("Enter the category of the item (A/B/C/D): ");
        category = sc.next().toUpperCase().charAt(0);

        discount=0;

        switch (category) {
            case 'A':
                discount = 60;
                break;
            case 'B':
                discount = 40;
                break;
            case 'C':
                discount = 20;
                break;
            case 'D':
                discount = 10;
                break;
            default:
                System.out.println("Invalid category!");
                sc.close();
                return;         }

       sp = mp - (mp * discount / 100);

        System.out.println("Discount applied: " + discount + "%");
        System.out.println("Selling Price: " + sp);


}
}