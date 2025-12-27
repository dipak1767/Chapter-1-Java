/* Write a java program to find a minimum between three numbers. */
import java.util.*;
public class minimumThree{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int a, b, c;
		System.out.println("Enter three numbers :");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		
		String str = (a<b && a<c) ? a+" is minimum" : (b<a && b<c) ? b+" is minimum" : c+" is minimum";
		System.out.println(str);
	}
}