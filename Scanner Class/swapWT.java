/* WAP to swap two number without using third variable. */
import java.util.*;
public class swapWT
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
	  int a, b;
	  
	  System.out.println("Enter two number ");
	  a = sc.nextInt();
	  b = sc.nextInt();
	  
	  a = a + b;
	  b = a - b;
	  a = a - b;
	  
	  System.out.println("After swapping value is "+ a +" "+ b);
   }
}