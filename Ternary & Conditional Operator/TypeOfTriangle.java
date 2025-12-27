/* WAP to check whether a triangle is equilateral , isoscale or scalene. */
import java.util.*;
public class TypeOfTriangle{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int a, b, c;
		System.out.println("Enter the Sides of triangle : ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		boolean isValid = (a+b>c && b+c>a && c+a>b);
		
		String str = isValid ? (a==b && b==c) ? "equilateral" : (a==b || b==c || a==c) ? "isoscale" : "scalene" : "Not valid triangle";
		System.out.println(str);                       
	}
}