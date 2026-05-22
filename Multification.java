// Write a program to print the multiplication table of a number N,entered by the users
import java.util.Scanner;
public class Multification {
    public static void main(String[]args)
    {
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       for(int i=1;i<=10;i++)
       {
        int m=n*i;
        System.out.println(n+"*"+i+"="+m);
       }

    }
    
}
