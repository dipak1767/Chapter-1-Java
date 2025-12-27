public class ascii
{
  public static void main(String x[])
  {
     int ascii = Integer.parseInt(x[0]);
	 char ch = (char) ascii;
     System.out.println(ascii+" is ASCII value of '"+ ch +"'");
  }
}