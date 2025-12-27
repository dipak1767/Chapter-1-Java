/*  WAP to read the age of a candidate and determine whether he is eligible to cast his/her own vote. */
import java.util.*;
public class voting{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter candidate age :");
		int age = sc.nextInt();
		
		String str = (age>=18) ? "eligible for vote" : "not eligible for vote";
		System.out.println(str);
	}
}