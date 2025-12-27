/* Given a score out of 100, print Excellent (≥90), Good (≥75), Average (≥50), Poor (< 50) */
import java.util.*;
public class grade{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter score of student out of 100 :");
		int s = sc.nextInt();
        
		String str = (s>=90) ? "Excellent" : (s>=75) ? "Good" : (s>=50) ? "Average" : "Poor";
		System.out.println(str);
	}
}