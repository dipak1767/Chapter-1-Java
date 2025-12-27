/* WAP to enter two numbers and perform all arithmetic operations. */
public class MathOpp
{
  public static void main(String x[])
  {
     int a = Integer.parseInt(x[0]);
     int b = Integer.parseInt(x[1]);
     
     System.out.println("Addition is "+ (a+b));
     System.out.println("Substraction is "+ (a-b));
     System.out.println("Multplication is "+ (a*b));
     System.out.println("Division is "+ (a/b));
     System.out.println("Remainder is "+ (a%b));
  }
}