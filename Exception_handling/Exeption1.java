import java.util.Scanner;
public class Exeption1
{
    public static void main(String []args)
    {
      Scanner sc = new Scanner(System.in); 
      System.out.println("Enter A First Number:");
        int a = sc.nextInt();
        
      System.out.println("Enter A Second Number:");
        int b = sc.nextInt();
        sc.close();
        try
        {
            int c = a / b;
            System.out.println("The Division of " + a + " and " + b + " is: " + c);
        }
        catch (ArithmeticException e)
        {
            System.out.println("Error: Division by zero is not allowed.");
        }
        
    }
}