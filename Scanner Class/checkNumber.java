/* WAP to check whether a number is a multiple of both 3 and 5 using logical AND (&&) operator.
Input: 15  Output: Multiple of both 3 and 5 */
import java.util.*;
public class checkNumber 
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
	  int num;
	  
	  System.out.println("Enter the number : ");
	  num = sc.nextInt();
	  
	  String str =((num%3==0) &&  (num%5==0))? "number is a multiple of both 3 and 5" : "number is not a multiple of both 3 and 5";
	  
	  System.out.println(str);
	  
	  
   }
}