import java.util.*;

public class tempCtoF
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
	  float cel;
	  
	  System.out.println("Enter temperature in celcius : ");
	  cel = sc.nextFloat();
	  
	  double fah = (cel * 9 / 5) + 32;
	  
	  System.out.println("The temperature in fahrenheit is "+ (float)fah);
   }
}