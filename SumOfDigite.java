// Write a Java method to compute the sum of the digits in an integer

public class SumOfDigite
 {
    public static void main(String[]args)
    {
        int n=1111111,sum=0,ld;
        while(n>0)
        {
          ld=n%10;
          sum=sum+ld;
          n=n/10;
        }
        System.out.println("sum of the digits in an integer :"+sum);
    }
}
