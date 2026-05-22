import java.util.Scanner;
public class Incomecalculator {
    public static void main(String[]args)
    {
        System.out.println("enter the salary ");
        Scanner sc=new Scanner(System.in);
        int salary=sc.nextInt();
        int tax;
       if(salary<=30000){
        tax=0;
       }
       else if(salary>=40000&&salary<=10000){
        tax=(int)(salary*0.2);
       }
       else{
        tax=(int)(salary*0.3);
       }
       System.out.println(tax);
    }
    
}
