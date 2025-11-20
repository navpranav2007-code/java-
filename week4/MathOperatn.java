package week4;

import java.util.Scanner;

/**
 * Write a description of class MathOperators here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MathOperatn
{
    public static void main ( String args[]){
        System.out.println("Enter your grade ");
 
        Scanner data = new Scanner (System.in);
        int a= data.nextInt();
        String positive="PASSED";
        String negetive="FAILED";
        
        
        String out=(a>=40)?positive:negetive;
        System.out.println(""+out);
        
        
        
    }
}
