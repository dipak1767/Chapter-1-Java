/* WAP to enter radius of a circle and find its diameter, area and circumference. */
public class Circle
{
   public static void main(String x[])
   {
      int radius = Integer.parseInt(x[0]);
	  
	  int diameter = 2 * radius;
	  double AOC = 3.14 * radius * radius; //Area of Cicle = 3.14 * r * r
	  double cf = 2 * 3.14 * radius; //Circumference of Circle = 2 * 3.14 * r
	  
	  System.out.println("The diameter of circle is "+ diameter );
	  System.out.println("The area of cicle is "+ AOC);
	  System.out.println("The circumference is "+ (float)cf);
   }   
}