/* WAP to print the ASCII value of a given character. */
public class ASCII
{
  public static void main(String x[])
   {
     char ch = x[0].charAt(0);
	 int ascii = ch;
	 
	 System.out.println("The ASCII value of "+ ch +" is "+ ascii);
   }
}