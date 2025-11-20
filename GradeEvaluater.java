import java.util.Scanner;

/**
 * Write a description of class GradeEvaluater here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GradeEvaluater
{
    public static void main(String[] args) {
        
        Scanner input= new Scanner(System.in);
        int grade= input.nextInt();
        
        String isValid= (grade >= 40)? "Pass" : "Fail";
        System.out.println(isValid);
    }
}