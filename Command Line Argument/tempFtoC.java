/* WAP to enter temperature in Fahrenheit and convert to Celsius. */
public class tempFtoC
{
   public static void main(String x[])
   {
      double  fah = Double.parseDouble(x[0]);
	  double cel = (fah - 32) * 5 / 9 ;
	  
      System.out.println("The temperature is in fahrenheit is "+ fah);
	  System.out.println("The temperature is in celcius is "+ (float)cel);
   }
}