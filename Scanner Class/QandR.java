/* Given two integers, WAP to find the quotient and remainder using only arithmetic operators.
   Input: dividend = 20, divisor = 3 Output: Quotient = 6, Remainder = 2  */
import java.util.*;
public class QandR
{
  public static void main(String x[])
 {
   Scanner sc = new Scanner(System.in);
   int num, div;
   
   System.out.println("Enter dividend and divisor : ");
   num = sc.nextInt();
   div = sc.nextInt();
   
   int Q = num / div;
   int r = num % div;
   
   System.out.println("Quotient is "+ Q);
   System.out.println("Remainder is "+ r);

 }
}