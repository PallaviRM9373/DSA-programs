// Write a Java program tocheckif a number is a palindrome in Java? ( 121 is a
// palindrome, 321 is not

import java.util.Scanner;
public class PalindromeNumber
 {
    public static void main(String[]args)
    {
      System.out.println("enter the input number");
      Scanner sc=new Scanner(System.in);
      int num=sc.nextInt();
      PalindromeNumber myobj=new PalindromeNumber();
      myobj.Palin(num);
      
    }
    public void Palin(int n )
    {
        int m=n;
        int rev=0;
        while(n>0)
        {
            int ld=n%10;
            rev=rev*10+ld;
            n=n/10;
        }
        if(m==rev)
        {
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
    
}
