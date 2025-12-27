/* WAP to calculate the compound intrest. */
public class CIApp
{
   public static void main(String x[])
   {
      float p = Float.parseFloat(x[0]); //principal amount
	  float r = Float.parseFloat(x[1]); //rate
	  float t = Float.parseFloat(x[2]); //time
	  
	  double A = p * (Math.pow(1+r/100,t)); 
	  double ci = A - p;
	  System.out.println("Compound interest is "+ ci);
	  System.out.println("Total amount is "+ A);
   }
}