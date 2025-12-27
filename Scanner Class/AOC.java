/* WAP to enter radius of a circle and find its diameter, area and circumference. */
import java.util.*;
public class AOC
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
	  float r,d;
	  double CF, AOC;
	  
	  System.out.println("Enter the radius of a circle : ");
	  r = sc.nextFloat();
	  
	  d = r * 2;
	  CF = 2 * 3.14 * r;
	  AOC = 3.14 * r * r;
	  
	  System.out.println("Diameter of circle is "+ d);
	  System.out.println("Circumference of circle is "+ (float)CF);
	  System.out.println("Area of circle is "+ AOC);
	  }
}