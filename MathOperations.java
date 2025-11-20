
/**
 * Write a description of class MathOperations here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MathOperations
{
    int a,b,c,d,e,f; //instance variable
    static int qty; // static variable
    public static void main(String[] args){
        int a= 10;
        int b= 20;
        int c= a+b;
        int d= b-a;
        int e= b/a;
        int f= a*b;
        //arithmetic
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        
        //relational
        System.out.println(a == b); 
        System.out.println(a != b); 
        System.out.println(a > b);
        System.out.println(a < b);
        
        //unary
        System.out.println(++a);
        System.out.println(a++);
        
        //logical
        System.out.println((a==10) && (b==20));
        System.out.println((a==10) || (b==20));
        
        //ternary
        int age= 18;
        String isvalid=( age>= 18)? "Driving is allowed" : "Driving is not allowed";
        System.out.println(isvalid);
        
        
        
        
    }
}