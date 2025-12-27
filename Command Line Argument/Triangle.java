/* WAP to calculate area of an equilateral triangle. */
public class Triangle
{
  public static void main(String x[])
  { 
     float side = Float.parseFloat(x[0]);
	 
	 double AOET = ((Math.sqrt(3)/4)*side*side); //Area of ET = (√3 / 4) * side * side
	 
	 System.out.println("The area of equilateral triangle is "+ (float)AOET);
  }  
}