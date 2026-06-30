import java.util.*;
class Primebtwno
{
    static boolean isPrime(int n)
    {
        if(n <= 1)
            return false;

        for(int i = 2; i * i <= n; i++)
        {
            if(n % i == 0)
                return false;
        }
        return true;
    }

    public static void main (String[] args)
    {
        Scanner s = new Scanner(System.in);

        int T = s.nextInt();

        while(T-- > 0)
        {
            int a = s.nextInt();
            int b = s.nextInt();

            for(int i = a; i <= b; i++)
            {
                if(isPrime(i))
                {
                    System.out.println(i);
                }
            }
            System.out.println();
        }
    }
}