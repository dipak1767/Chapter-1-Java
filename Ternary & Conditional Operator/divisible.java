/* WAP to check whether a number is divisible by 5 and 11 or not. */
import java.util.*;
public class divisible{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		
		System.out.println((num%5==0 && num%11==0) ? "divisible" : "not divisible");
	}
}