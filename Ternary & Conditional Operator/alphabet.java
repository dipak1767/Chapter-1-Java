/*  Write a java program to input any alphabet and check whether it is vowel or consonant. */
import java.util.*;
public class alphabet{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the any alphabet : ");
		char ch = sc.next().charAt(0);
		
		String str = (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') ? "vowel" : "consonant";
		System.out.println(str);
	}
}