/* WAP to enter two numbers and perform all arithmetic operations. */
import java.util.*;
public class MathOpp
{
  public static void main(String x[])
  {
     Scanner sc = new Scanner(System.in);
     int a, b;
     System.out.println("Enter the two number : ");
     a = sc.nextInt();
     b = sc.nextInt();
     
     System.out.println("Addition is "+ (a+b));
     System.out.println("Substraction is "+ (a-b));
     System.out.println("Multplication is "+ (a*b));
     System.out.println("Division is "+ (a/b));
     System.out.println("Remainder is "+ (a%b));
  }
}