/* Write a java program to find the minimum between two numbers. */
import java.util.*;
public class minimum{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers :");
		int a = sc.nextInt();
        int b = sc.nextInt();
		
		String str = (a < b) ? a+" is minimum" : b+" is minimum";
		System.out.println(str);
	}
}