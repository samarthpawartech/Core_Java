class bank
{
    void bankDetails()
    {
        System.out.println("Bank details");
    }
}

class savings extends bank
{
    void deposit()
    {
        System.out.println("Deposit in savings account");
    }
}

class current extends savings
{
    void withdraw()
    {
        System.out.println("Withdraw from current account");
    }
}

public class multilevel_inheritance {
    public static void main(String[] args) {
        current c = new current();
        c.bankDetails();
        c.deposit();
        c.withdraw();
    }
}