/* Print a grade using ternary operators:
   90+: A    80–89: B   70–79: C  <70: F  */
import java.util.*;
public class marks{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the mark :");
		int m = sc.nextInt();
		
		String str = (m>=90) ? "A" : (m>=80) ? "B" : (m>=70) ? "C" : "F";
		System.out.println(str);
	}
}