public class square
{
   public static void main(String x[])
   {
      int num = Integer.parseInt(x[0]);
	  
	  int square = num * num;
	  double squareRoot = Math.sqrt(num);
	  System.out.println("The square of "+num+" is "+ square +"\nThe squareroot of "+num+" is "+ squareRoot);
   }
}