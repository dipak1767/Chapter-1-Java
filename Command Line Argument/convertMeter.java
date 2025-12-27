/* WAP to enter length in centimeter and convert into meter and kilometer. */
public class convertMeter
{
   public static void main(String x[])
   {
     int cent = Integer.parseInt(x[0]);

	 double M = cent / 100;
	 double KM = M / 1000;
	
	 System.out.println("The meter is "+ M);
	 System.out.println("The kilometer is "+ KM);
   }  
}