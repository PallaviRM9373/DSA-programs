//Write a Java program to get a number from the user and  print whether it is positive or negative
import java.util.*;
public class Positivenegativecheck {
    public static void main(String[]args){
        System.out.println("enter the number");
        Scanner my= new Scanner(System.in);
        int num=my.nextInt();
        String values=num>0?"positive number":"negative number";
        System.out.println(values);
    }
    
}
