/* WAP to calculate area of an equilateral triangle. */
import java.util.*;
public class ETriangle
{
  public static void main(String x[])
  { 
     Scanner sc = new Scanner(System.in);
     float side;
	 
	 System.out.println("Enter side of Equilateral triangle");
	 side = sc.nextFloat();
	 
	 double AOET = ((Math.sqrt(3)/4)*side*side); 
	 
	 System.out.println("The area of equilateral triangle is "+ (float)AOET);
  }  
}