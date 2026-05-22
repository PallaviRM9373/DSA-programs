import java.util.*;
public class Primenumber
 {
      public static void main(String[]args){
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean isprime=true;
        if(n==2){
            System.out.println("prime number");
        }
        else{
            for(int i=2;i<=n-1;i++){
            if(n%i==0){
                isprime=false;
                
            }
        }
        if(isprime==true){
            System.out.println("prime number");
        }
        else{
            System.out.println("not prime number");
        }
        }
        
      }
}
