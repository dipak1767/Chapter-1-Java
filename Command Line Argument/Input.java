/* WAP to input all basic data types and print its output. */
public class Input
{
  public static void main(String x[])
  {
     int a = Integer.parseInt(x[0]);
     char ch = (x[1]).charAt(0);
     float f = Float.parseFloat(x[2]);
     double d = Double.parseDouble(x[3]);
     long b = Long.parseLong(x[4]);
     
     System.out.println("a="+a);
     System.out.println("ch="+ch);
     System.out.println("f="+f);
     System.out.println("d="+d);
     System.out.println("b="+b);
  }
}