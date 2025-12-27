/* WAP to enter marks of five subjects and calculate total marks and percentage. */
import java.util.*;
public class TPApp
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
	  int M, H, E, S, G;
	  
	  System.out.println("Enter marks of five subjects");
      M = sc.nextInt();
	  H = sc.nextInt();
	  E = sc.nextInt();
	  S = sc.nextInt();
	  G = sc.nextInt();
	  
	  double total = M + H + E + S + G;
      double Percentage = total / 5; 	
	  
      System.out.println("Total marks of five subject is "+ total);
	  System.out.println("The Percentage is "+ Percentage);
   }
}