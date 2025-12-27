/* Given a number 1–7, print the day name. */
import java.util.*;
public class day{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :");
		int n = sc.nextInt();
		
		String str = (n==1) ? "Monday" : (n==2) ? "Tuesday" : (n==3) ? "Wednsday" : (n==4) ? "Thursday" : (n==5) ? "Friday" : (n==6) ? "Saturday" : (n==7) ? "sunday" : "enter 1-7";
		System.out.println(str);
	}
}
