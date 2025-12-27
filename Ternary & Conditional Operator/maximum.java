/*  Write a java program to find maximum between three numbers. */
import java.util.*;
public class maximum{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int a, b, c;
		System.out.println("Enter three numbers :");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		String str = (a>b && a>c) ? a+" is maximum" : (b>a && b>c) ? b+" is maximum" : c+" is maximum";
		System.out.println(str);
	}
}