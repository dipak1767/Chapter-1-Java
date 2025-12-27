/* Given a student’s score, print Pass if it’s 40 or above, otherwise print Fail. */
import java.util.*;
public class PassFail{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student score :");
		int score = sc.nextInt();
		
		String str = (score >= 40) ? "Student pass" : "Student fail";
		System.out.println(str);
	}
}