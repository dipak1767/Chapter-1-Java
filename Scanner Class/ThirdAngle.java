/* WAP to enter two angles of a triangle and find the third angle. */
import java.util.Scanner;
public class ThirdAngle
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
      int a, b;

      System.out.println("Enter the value of two triangle : ");
      a = sc.nextInt();
      b = sc.nextInt();
	  
	  int c = 180 - (a + b);
	  
	  System.out.println("The third angle of triangle is "+ c);
   }
}