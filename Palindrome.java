import java.util.Scanner;
public class Palindrome
{
    public static void main(String[]args){
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int c,a,s=0;
        c=n;
        while(n>0)
        {
            a=n%10;
            s=(s*10)+a;
            n=n/10;

        }
        if(c==s)
        {
            System.out.println("the number is palindrome");
        }
        else{
            System.out.println("the number is not palindrome");
        }
    }
}
