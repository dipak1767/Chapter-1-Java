/* WAP to enter temperature in Fahrenheit and convert to Celsius. */
import java.util.*;
public class tempFtoC
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
	  double fah;
	  
	  System.out.println("Enter temperature in fahrenhiet : ");
	  fah = sc.nextFloat();
	  
	  double cel = (fah - 32) * 5 / 9;
	  
	  System.out.println("The temperature in celcius is "+ (float)cel);
   }

}