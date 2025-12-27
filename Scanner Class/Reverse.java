/* WAP to reverse a number without using loop.
   Input a number: 123    Reverse number: 321 */
import java.util.*;
public class Reverse
{
    public static void main(String x[]) 
    {
        Scanner sc = new Scanner(System.in);
        int n, rem, rev = 0;

        System.out.println("Enter the number : ");
        n = sc.nextInt();
       
        rem = n % 10; //123 % 10 = 3
        rev = rev * 10 + rem; //0*10+3= 0+3= 3
        n = n / 10; //121 / 10 = 12.1 = 12

        rem = n % 10; //12 % 10 = 2
        rev = rev * 10 + rem; //3*10+2= 30+2= 32
        n = n / 10; //12 / 10 = 1.2 = 1

        rem = n % 10; //1 % 10 = 1
        rev = rev * 10 + rem; //32*10+1= 320+1= 321

        System.out.println("Reverse number is "+ rev);
    }
} 