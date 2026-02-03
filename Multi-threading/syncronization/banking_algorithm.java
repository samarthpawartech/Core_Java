import java.util.Scanner;

class account 
{
    int balance;
    account(int b)
    {
        balance = b;
    
    }
    
    boolean isSufficient(int wb) 
    {
        if(balance >= wb)
        {
            return true;
        } else
        {
            return false;
        }
    }
    void withdraw(int wb)
    {
        balance= balance - wb;

        System.out.println("Withdrawal balance is: " + wb);

        System.out.println("Current balance is: " + balance);
    }    
} // Close account class

class coustomer 
{
    String name;
    account acc;
    coustomer(String n, int b)
    {
        name = n;
        acc = new account(b);
    }
   public void run()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println(name + " Enter the amount to withdraw: ");
        int wb = sc.nextInt();
        withdraw(wb);
        sc.close();
    }
    synchronized void withdraw(int wb)
    {
        if(acc.isSufficient(wb))
        {
            acc.withdraw(wb);
        } else
        {
            System.out.println("Insufficient balance");

            System.out.println("Current balance is: " + acc.balance);
        }
    }
} 
class banking_algorithm {
    public static void main(String[] args)
     {
        coustomer c1 = new coustomer("PRASHANT", 1000);
        coustomer c2 = new coustomer("ASHWINI", 500);
        
        Thread t1 = new Thread(() -> c1.run());
        Thread t2 = new Thread(() -> c2.run());
        
        t1.start();
        t2.start();
        
    }
}