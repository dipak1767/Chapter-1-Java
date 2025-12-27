/* Write a java program to find the maximum between two numbers. */
import java.util.*;
public class maximumTwo{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers :");
		int a = sc.nextInt();
        int b = sc.nextInt();
		
		String str = (a > b) ? a+" is maximum" : b+" is maximum";
		System.out.println(str);
	}
}