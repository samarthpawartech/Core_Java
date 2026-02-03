import java.util.Scanner;

public class Exeption2 {
    public static void main(String[] args) {
        int Withdraw;
        int currentBalance=10000; 
        Scanner sc = new Scanner (System.in);
        while (true) 
    {
            
        System.out.println("Enter the amount to withdraw:");
        Withdraw = sc.nextInt();
        try
         {
            if (Withdraw > currentBalance) 
            {
                throw new ArithmeticException("Withdrawal amount exceeds limit.");
            }
            currentBalance = 10000 - Withdraw;

            System.out.println("Withdrawal successful. Current balance: " + currentBalance);

        } 
        catch (ArithmeticException e)
         {
            System.out.println("Error: " + e.getMessage());
        } 
        finally {
            sc.close();
            System.out.println("Thank you for using our service.");
        }

    } 

    }
}
