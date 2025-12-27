/* WAP to print the ASCII value of a given character. */
import java.util.Scanner;
public class ASCII
{
  public static void main(String x[])
   {
     Scanner sc = new Scanner(System.in);
     char ch;

     System.out.println("Enter the character : ");
     ch = sc.next().charAt(0);
	   int ascii = ch;
	 
	   System.out.println("The ASCII value of "+ ch +" is "+ ascii);
   }
}