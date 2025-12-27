/* WAP to enter length and breadth of a rectangle and find its area. */
public class AORectangle
{
   public static void main(String x[])
   {
      int l = Integer.parseInt(x[0]);
	  int b = Integer.parseInt(x[1]);
	  int AOR = l * b; //Area of Rectangle = length * breadth
	  
	  System.out.println("The area of rectangle is "+ AOR);
   }
}