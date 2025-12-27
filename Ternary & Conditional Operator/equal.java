/*  WAP to accept two integers and check whether they are equal or not. */
import java.util.*;
public class equal{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two number :");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		String str = (a==b) ? "equal number" : "not equal number";
		System.out.println(str);
	}
}