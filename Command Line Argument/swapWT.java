/* WAP to swap two number without using third variable. */
public class swapWT
{
  public static void main(String x[])
  {
    int a = Integer.parseInt(x[0]);
	int b = Integer.parseInt(x[1]);
	
	 a = a + b;
	 b = a - b;
	 a = a - b;
	
	System.out.println("Swap Number is "+ a + " and "+ b);
  }
}