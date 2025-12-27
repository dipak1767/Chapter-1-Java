/* WAP to calculate the simple intrest. */
import java.util.*;
public class SIApp
{
  public static void main(String x[])
  {
     Scanner sc = new Scanner(System.in);
	 int P, R, T;
	 
	 System.out.println("Enter principal amount, rate and time respectively : ");
	 P = sc.nextInt();
	 R = sc.nextInt();
	 T = sc.nextInt();
	 int SI = (P * R * T)/100;
	 
	 System.out.println("Simple Intrest is "+ SI);
  }	 
}	 