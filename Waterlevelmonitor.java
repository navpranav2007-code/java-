import java.util.Scanner;

/**
 * Write a description of class Waterlevelmonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Waterlevelmonitor
{
    public static void main (String[]args)
    {
        Scanner data= new Scanner (System.in);
        System.out.println("Enter the water level");
        int level= data.nextInt();
        System.out.println("The water level is :"+level);
        String warning_a="Warning the level of water is less than 1000l";
        String warning_b="Status:normal ";
        String out=(level>1000)?warning_b:warning_a;
        System.out.println(""+out);
    
        
        
    }
}
