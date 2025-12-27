
public class MtoH
{
   public static void main(String x[])
   {
      int min = Integer.parseInt(x[0]);
	  
	  int h = min / 60;
       min = min % 60;	  
      System.out.println("Time is "+ h +" hours and "+ min +" minutes");
   }
}