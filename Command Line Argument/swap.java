/* WAP to swap two number using third variable. */
public class swap
{
  public static void main(String x[])
  {
    int a = Integer.parseInt(x[0]);
	  int b = Integer.parseInt(x[1]);
	
    
    int c = a;
	      a = b;
	      b = c;
	
	System.out.println("Swap Number is "+ a + " and "+ b);
  }
}