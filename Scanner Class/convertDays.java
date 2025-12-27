/*  WAP to convert days to years, month and week. */
import java.util.*;
public class convertDays
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
	  int days;

	  System.out.println("Enter the days : ");
	  days = sc.nextInt();
	 
	  int y = days / 365;
	  int rD = days % 365;
	  int m = rD / 30;
	     rD = rD % 30;
	  int w = rD / 7;
	  
	  System.out.println(y +" years, "+ m +" months, "+ w +" weeks");
	  
   }
}