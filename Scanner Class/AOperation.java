import java.util.*;
public class AOperation
{
   public static void main(String c[])
   {
      Scanner x = new Scanner(System.in);
	  int a, b;
	  
	  System.out.println("Enter the first number : ");
	  a = x.nextInt();
	  System.out.println("Enter the second number : ");
	  b = x.nextInt();
	  
	  System.out.println("Addition is : "+ (a+b));
	  System.out.println("Substraction is : "+ (a-b));
	  System.out.println("Multiplication is : "+ (a*b));
	  System.out.println("Division is : "+ (a/b));
	  System.out.println("Reminder is : "+ (a%b));
   }   
}