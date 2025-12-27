/* WAP to enter marks of five subjects and calculate total marks and percentage. */
public class TPApp
{
   public static void main(String x[])
   {
      int MM = Integer.parseInt(x[0]);
	  int EM = Integer.parseInt(x[1]);
      int SM = Integer.parseInt(x[2]);
      int HM = Integer.parseInt(x[3]);
      int GM = Integer.parseInt(x[4]);	

      int Total = MM + EM + SM + HM + GM;
      float Percentage =(float)(Total)/5; 	
	  
      System.out.println("Total marks of five subject is "+ Total);
	  System.out.println("The Percentage is "+ Percentage);
   }
}