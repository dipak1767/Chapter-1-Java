/* WAP to calculate the simple intrest. */
public class SIApp
{
  public static void main(String x[])
  {
   int P = Integer.parseInt(x[0]);
	 int R = Integer.parseInt(x[1]);
	 int T  = Integer.parseInt(x[2]);
	 
	 int SI = (P * R * T)/100; //Simple Interest = principal amount * rate * time / 100
	 
	 System.out.println("Simple Intrest is "+ SI);
  }	 
}	 