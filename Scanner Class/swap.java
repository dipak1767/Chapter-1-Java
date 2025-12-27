/* WAP to swap two number using third variable. */
import java.util.Scanner;
public class swap
{
  public static void main(String x[])
  {
    Scanner sc = new Scanner(System.in);
    int a, b;

    System.out.println("Enter the the 2 number : ");
    a = sc.nextInt();
    b = sc.nextInt();

    int c = a;
	      a = b;
	      b = c;
	
	  System.out.println("After swapping number is "+ a + " and "+ b);
  }
}