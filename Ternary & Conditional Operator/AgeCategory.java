/* Given age, print category:
   Teen (13–19)
   Adult (20–59)
   Senior (60+)     */
import java.util.*;
public class AgeCategory{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age :");
		int age = sc.nextInt();
		
		String str = (age>=13 && age<=19) ? "Teen" : (age>=20 && age<=59) ? "Adult" : (age>=60) ? "Senior" : "wrong age";
		System.out.println(str);
	}
}