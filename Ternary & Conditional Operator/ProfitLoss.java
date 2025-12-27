/* WAP to input cost price and selling price of a product and check profit or loss. */
import java.util.*;
public class ProfitLoss{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter cost price and selling price of product : ");
		int cp = sc.nextInt();
		int sp = sc.nextInt();
		
		System.out.println((cp<sp) ? "profit" : "loss");
	}
}