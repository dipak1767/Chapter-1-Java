import java.util.*;
public class CIApp
{
   public static void main(String x[])
   {
       Scanner sc = new Scanner(System.in);
	   float p, r, t;
	   System.out.println("Enter pricipal amount, rate and time ");
	   p = sc.nextFloat();
	   r = sc.nextFloat();
	   t = sc.nextFloat();
	  
	  double A = p * (Math.pow(1+r/100,t));
	  double ci = A - p;
	  System.out.println("interes is "+ ci);
   }
}