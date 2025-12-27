 /* WAP that reads a number and display the cube. */
public class cube
{
   public static void main(String x[])
   {
      int num = Integer.parseInt(x[0]);
	  
	  int cube = num * num * num;
	  
      System.out.println("The number is "+ num);
	  System.out.println("The cube of this number is "+ cube);
   }
}