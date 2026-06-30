//Factorial program//
import java.util.*;
public class Fact {  
    public static void main(String[] args) 
    {
      Scanner sc =new Scanner(System.in);
      int n = sc.nextInt();
      int res =1;
      for(int i =2;i<=n;i++)
      {
        res = res*i;
      }
      System.out.println(res);
      sc.close();
    }
}
