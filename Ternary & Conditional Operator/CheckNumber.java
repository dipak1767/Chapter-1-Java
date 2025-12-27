/* WAP to check whether a number is positive , negative or zero. */
import java.util.*;
public class CheckNumber{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		
		String str = (num>0) ? "positive" : (num<0) ? "negative" : "zero";
        System.out.println(str);		
	}
}