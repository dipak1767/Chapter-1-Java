/*  WAP that takes an alphabet character and toggles its case 
    using ASCII values and operators. */
import java.util.*;
public class toggleASCII
{
   public static void main(String x[])
   {
      Scanner sc = new Scanner(System.in);
      //input
	  System.out.println("Enter the character");
	  char ch=sc.next().charAt(0);//a-->A    C--->c
      int ascii = (ch);
	  
	  char ch1=(ch>='A'&&ch<='Z')?(char)(ch+32):(char)(ch-32);
	  System.out.println(ch1);
   }
}