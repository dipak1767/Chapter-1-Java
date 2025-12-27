/* WAP to enter temperature in Celsius and convert it into Fahrenheit. */
public class tempCtoF
{
   public static void main(String x[])
   {
      double  cel = Integer.parseInt(x[0]);
	  double fah = (cel * 9 /5) + 32;
	  
      System.out.println("The temperature is in celcius is "+ cel);
	   System.out.println("The temperature is in fahrenhiet is "+ (float)fah);
   }
}