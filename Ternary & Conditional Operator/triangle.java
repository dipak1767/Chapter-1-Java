/* Write a Java program to check whether a triangle is valid or not. */
import java.util.*;
public class triangle{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int a, b, c;
		System.out.println("Enter the three angle of triangle : ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		int T = a + b + c;
		
		String str = (T==180) ? "Valid" : "Not valid";
		System.out.println(str);
	}
}
	