// Write a method named isEven that accepts an int argument. The method
 //should return true if the argument is even, or false otherwise. Also write a program to test your
 //method

public class EvenOddMethode
 {
    public static void main(String[]args)
    {
      int n=9;
      inEven(n);
      
    }
     public static void inEven(int n)
     {
         if(n%2==0)
         {
            System.out.println("given number is even number");
         }
         else{
            System.out.println("the given number is odd number");
         }

     }
}
