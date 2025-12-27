/* WAP to check whether number is palindrome or not. 
       Ex. 11=11, 121=121, 141=141  */
import java.util.*;
public class Palindrome
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
      int num, rem, rev=0, n;

      System.out.println("Enter the number ");
      num = sc.nextInt();

      rem = num % 10; //121 % 10 = 1
	  rev = rev * num + rem; //0 * 121 + 1 = 1
	  n = num / 10; //121 / 10 = 12
	  
	  rem = n % 10; //12 % 10 = 2
	  rev = rev * 10 + rem; //1*10+2= 12
	   n = n / 10; //12 / 10 = 1.2 = 1
	  
	  rem = n % 10; //1 % 10 = 1
	  rev = rev * 10 + rem; //12*10+1= 121
	
	  
	  String str = (num == rev)? num+" is palidrome number" : num+" is not palidrome number";
	  
	  System.out.println(str);
	  
   }
}