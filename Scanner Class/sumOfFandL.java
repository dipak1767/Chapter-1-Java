/* WAP to calculate sum of first and last digit of a number without using loop.
             Input : 123  Output : 4 */
import java.util.*;
public class sumOfFandL
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);
        int num, F, L;

        System.out.println("Enter the number : ");
        num = sc.nextInt();

        F = num / 100;
        L = num % 10;

        int sum = F + L;

        System.out.println("The sum of first and last digit is "+ sum);
    }
} 