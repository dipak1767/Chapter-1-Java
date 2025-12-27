/* WAP to find first and last digit of a number without using loop in three digit. */
public class FandLDigit
{
    public static void main(String x[])
    {
        int num = Integer.parseInt(x[0]);

        int F = num / 100;
        int L = num % 10;
        
        System.out.println("The first digit is "+ F);
        System.out.println("The Last digit is "+ L);
    }
}