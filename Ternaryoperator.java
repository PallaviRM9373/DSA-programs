import java.util.*;
public class Ternaryoperator {
    public static void main(String[]args){
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
       int num=sc.nextInt();
        String Guess=(num>35)?"pass":"fail";
        System.out.println(Guess);
    }
    
}
