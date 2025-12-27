/*  WAP to input any character and check whether it is alphabet, digit or special character. */
import java.util.*;
public class CheckChar{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the any character : ");
		char ch = sc.next().charAt(0);
		
		String str = (ch>='A' && ch<='Z' || ch>='a' && ch<='z') ? "alphabet" : (ch>='0' && ch<='9') ? "digit" : "special character";
		System.out.println(str);
	}
}