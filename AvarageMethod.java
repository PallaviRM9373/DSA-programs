//Write a Java method to compute the average of three numbers.
import java.util.Scanner;
public class AvarageMethod
 {
    public static void main(String[]args)
    {
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int n3=sc.nextInt();
        Avarage(n1,n2,n3);
    }
    public static void Avarage(int a,int b,int c)
    {
        int avg=(a+b+c)/3;
        System.out.println(avg);
    }
    
}
