/* WAP that reads a number and display the cube. */
import java.util.*;
public class cube
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
      int num;

      System.out.println("Enter the number : ");
      num = sc.nextInt();
	   int cube = num * num * num;
	  
	   System.out.println("The cube of "+ num +" is "+ cube);
   }
}