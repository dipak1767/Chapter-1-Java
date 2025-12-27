/* WAP to check whether character is alphabetic or not. */
import java.util.*;
public class alphabetic{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :");
		char ch = sc.next().charAt(0);
		
        System.out.println((ch>='A' && ch<='Z' || ch>='a' && ch<='z') ? "alphabetic" : "not alphabetic");		
	}	
}