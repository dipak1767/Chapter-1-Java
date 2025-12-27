/* WAP to enter length and breadth of a rectangle and find its area. */
import java.util.Scanner;
public class AORectangle
{
   public static void main(String x[])
   {
     Scanner sc = new Scanner(System.in);
     int l, b;
     
     System.out.println("Enter the length and breadth of rectangle : ");
     l = sc.nextInt();
     b = sc.nextInt();

	  int AOR = l * b; //Area of Rectangle = length * breadth
	  
	  System.out.println("The area of rectangle is "+ AOR);
   }
}