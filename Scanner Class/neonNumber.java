/* WAP to check whether number is neon or not.   Input : 9
Output : Neon Number Explanation: square is 9*9 = 81 and sum of the digits of the square is 9. */
import java.util.*;
public class neonNumber
{
   public static void main(String x[])
  {
   Scanner sc = new Scanner(System.in);
   int num;
   
   System.out.println("Enter the number : ");
   num = sc.nextInt();
   
   int sq = num * num;
   int a = sq % 10;
   int b = sq / 10;
   int sum = a + b;

   String str = (num == sum)? num+" is neon number" : num+" is not neon number"; 
   System.out.println(str);   
  }
}