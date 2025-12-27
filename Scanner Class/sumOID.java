/* WAP to compute the sum of an integer's digits. */
import java.util.*;
public class sumOID
{
    public static void main(String x[]) 
    {
        Scanner sc = new Scanner(System.in);
        int num, a, b, c;

        System.out.println("Enter the number : ");
        num = sc.nextInt();

          a = num % 10; //123 % 10 = 3
        num = num / 10; //123 / 10 = 12

          b = num % 10; //12 % 10 = 2
        num = num / 10; //12 / 10 = 1

          c = num;

        int sum = a + b + c;

        System.out.println("The sum of digits is "+ sum);
    }
}