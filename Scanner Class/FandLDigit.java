/* WAP to find first and last digit of a number without using loop in three digit. */
import java.util.*;
public class FandLDigit
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Enter the number : ");
        num = sc.nextInt();

        int F = num / 100;
        int L = num % 10;
        
        System.out.println("The first digit is "+ F);
        System.out.println("The Last digit is "+ L);
    }
}