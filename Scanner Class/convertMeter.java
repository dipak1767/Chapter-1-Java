/* WAP to enter length in centimeter and convert into meter and kilometer. */
import java.util.*;
public class convertMeter
{
   public static void main(String x[])
   {
     Scanner sc = new Scanner(System.in);
     int cent;

     System.out.println("Enter length in centimeter : ");
     cent = sc.nextInt();

	 double M = cent / 100;
	 double KM = M / 1000;
	
	 System.out.println("The meter is "+ M);
	 System.out.println("The kilometer is "+ KM);
   }  
}