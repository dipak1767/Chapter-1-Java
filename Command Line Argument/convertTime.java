/* WAP to convert seconds to hours, minutes and seconds. */
public class convertTime
{
   public static void main(String x[])
   {
      int second = Integer.parseInt(x[0]);
	  //ex.Second = 3665
	  int min = second / 60; //first second convert into minutes 3665/60=61
	  int hours = min / 60; //then minutes into hours 61/60=1
	   min = min % 60; //remainder 61%60=1
	  int s = second % 60; //remainder 3665%60=5
	  
	  
	  System.out.println("Time is "+ hours +" hours, "+ min +" minutes and "+ s +" seconds");
	 
   }
}