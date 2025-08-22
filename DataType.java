import java.util.Scanner;

public class DataType
{
    public static void main(String[] args)
    {
        try (Scanner sc = new Scanner(System.in))
        {

            int T = sc.nextInt();
            for (int i = 0; i < T; i++)
            {
            try
            {
                long n = sc.nextLong(); //baca input sebagai long
                System.out.println(n + " can be fitted in:");
                if (n >= Byte.MIN_VALUE && n <= Byte.MAX_VALUE)
                    {
                        System.out.println("* byte");
                    }
                if (n >= Short.MIN_VALUE && n <= Short.MAX_VALUE)
                    {
                        System.out.println("* short");
                    }
                if (n >= Integer.MIN_VALUE && n <= Integer.MAX_VALUE)
                    {
                    System.out.println("* int");
                    }
                    System.out.println("* long");
                } catch (Exception e) //jika angka terlalu besar dari long
                {
                    String bigNum = sc.next();
                    System.out.println(bigNum + " can't be fitted anywhere.");
                }   
            }
        }
    }
}