/* WAP to Check Number Is Spy Number or Not.
Example :  A number is said to be a Spy number if the sum of all 
the digits is equal to the product of all digits.
     Input : 1412     Output : Spy Number 
Explanation : sum = (1 + 4 + 1 + 2) = 8
              product = (1 * 4 * 1 * 2) = 8
              since, sum == product == 8          */
import java.util.*;
public class spyNumber
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
      int num, rev=0, a, b, c, d, sum, product;

      System.out.println("Enter the number ");
      num = sc.nextInt();
      //ex. num = 1412
      a = num % 10; //2
	  rev = rev * num + a; //2
	  num = num / 10; //141
	  
	  b = num % 10; //1
	  rev = rev * 10 + b; //21
	   num = num / 10; //14
	  
	  c = num % 10; //4 
	  rev = rev * 10 + c; //214
	   d = num / 10; //1
	   
	   sum = a + b + c + d;
	   product = a * b * c * d;
	   
	  
	  String str = (sum == product)? "It is spy number" : "It is not spy number";
	  
	  System.out.println(str);
   }
}